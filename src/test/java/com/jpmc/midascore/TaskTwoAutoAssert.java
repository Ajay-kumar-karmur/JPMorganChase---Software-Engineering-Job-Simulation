package com.jpmc.midascore;

import com.jpmc.midascore.component.TransactionListener;
import com.jpmc.midascore.foundation.Transaction;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@DirtiesContext
@EmbeddedKafka(partitions = 1, brokerProperties = {"listeners=PLAINTEXT://localhost:9092", "port=9092"})
public class TaskTwoAutoAssert {
    static final Logger logger = LoggerFactory.getLogger(TaskTwoAutoAssert.class);

    @Autowired
    private KafkaProducer kafkaProducer;

    @Autowired
    private FileLoader fileLoader;

    @Autowired
    private TransactionListener transactionListener;

    @Test
    void asserts_first_four_transaction_amounts() throws InterruptedException {
        transactionListener.clear();
        String[] transactionLines = fileLoader.loadStrings("/test_data/poiuytrewq.uiop");
        for (String transactionLine : transactionLines) {
            kafkaProducer.send(transactionLine);
        }

        // wait up to 5 seconds for messages to be consumed
        int attempts = 0;
        while (transactionListener.getReceivedTransactions().size() < 4 && attempts < 50) {
            Thread.sleep(100);
            attempts++;
        }

        List<Transaction> received = transactionListener.getReceivedTransactions();
        assertTrue(received.size() >= 4, "Expected at least 4 transactions to be received");

        assertEquals(122.86f, received.get(0).getAmount(), 0.001f);
        assertEquals(42.87f, received.get(1).getAmount(), 0.001f);
        assertEquals(161.79f, received.get(2).getAmount(), 0.001f);
        assertEquals(22.22f, received.get(3).getAmount(), 0.001f);

        logger.info("First four amounts verified: {}, {}, {}, {}",
                received.get(0).getAmount(), received.get(1).getAmount(), received.get(2).getAmount(), received.get(3).getAmount());
    }
}
