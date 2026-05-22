package com.jpmc.midascore.component;

import com.jpmc.midascore.foundation.Transaction;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.beans.factory.annotation.Autowired;

@Component
public class TransactionListener {

    // Thread-safe list to capture incoming transactions for tests/inspection
    private final List<Transaction> receivedTransactions = new CopyOnWriteArrayList<>();

    @Autowired
    private TransactionProcessor transactionProcessor;

    @KafkaListener(topics = "${general.kafka-topic}", groupId = "midas-group")
    public void listen(@Payload Transaction transaction) {
        // capture for tests and also log to stdout for visibility
        receivedTransactions.add(transaction);
        System.out.println("Received transaction amount: " + transaction.getAmount());

        // Process transaction: validate, persist, and update balances
        try {
            transactionProcessor.process(transaction);
        } catch (Exception e) {
            System.err.println("Failed to process transaction: " + e.getMessage());
        }
    }

    // Accessor used by tests to verify received messages
    public List<Transaction> getReceivedTransactions() {
        return receivedTransactions;
    }

    // Helper to clear captured transactions between test runs
    public void clear() {
        receivedTransactions.clear();
    }
}