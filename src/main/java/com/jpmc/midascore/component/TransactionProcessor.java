package com.jpmc.midascore.component;

import com.jpmc.midascore.entity.TransactionRecord;
import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.repository.TransactionRecordRepository;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import com.jpmc.midascore.foundation.IncentiveResponse;

@Component
public class TransactionProcessor {

    private final UserRepository userRepository;
    private final TransactionRecordRepository transactionRecordRepository;

    @Autowired
    private RestTemplate restTemplate;

    public TransactionProcessor(UserRepository userRepository, TransactionRecordRepository transactionRecordRepository) {
        this.userRepository = userRepository;
        this.transactionRecordRepository = transactionRecordRepository;
    }

    @Transactional
    public void process(Transaction transaction) {
        long senderId = transaction.getSenderId();
        long recipientId = transaction.getRecipientId();
        float amount = transaction.getAmount();

        UserRecord sender = userRepository.findById(senderId);
        UserRecord recipient = userRepository.findById(recipientId);

        // Validate existence and sufficient funds
        if (sender == null) return;
        if (recipient == null) return;
        if (sender.getBalance() < amount) return;

        // Call incentive API (best-effort). If it fails, incentive = 0
        float incentiveAmount = 0f;
        try {
            IncentiveResponse response = restTemplate.postForObject("http://localhost:8080/incentive", transaction, IncentiveResponse.class);
            if (response != null) {
                incentiveAmount = response.getIncentive();
            }
        } catch (Exception e) {
            // ignore and continue with zero incentive
            System.err.println("Incentive API error: " + e.getMessage());
        }

        // Persist transaction record and update balances atomically
        TransactionRecord record = new TransactionRecord(sender, recipient, amount, incentiveAmount);
        transactionRecordRepository.save(record);

        sender.setBalance(sender.getBalance() - amount);
        recipient.setBalance(recipient.getBalance() + amount + incentiveAmount);

        userRepository.save(sender);
        userRepository.save(recipient);
    }
}
