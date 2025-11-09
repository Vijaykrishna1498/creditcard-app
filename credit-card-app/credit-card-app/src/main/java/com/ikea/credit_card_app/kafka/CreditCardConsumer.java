//package com.ikea.credit_card_app.kafka;
//
//import org.springframework.kafka.annotation.KafkaListener;
//import org.springframework.stereotype.Service;
//
//@Service
//public class CreditCardConsumer {
//
//    // Kafka topic name must match producer's
//    private static final String TOPIC = "credit-card-topic";
//
//    @KafkaListener(topics = TOPIC, groupId = "credit-card-group")
//    public void consume(String message) {
//        System.out.println("📩 Received message from Kafka: " + message);
//    }
//}