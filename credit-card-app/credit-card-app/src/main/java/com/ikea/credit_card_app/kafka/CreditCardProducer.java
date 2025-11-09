//package com.ikea.credit_card_app.kafka;
//
//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.stereotype.Service;
//
//@Service
//public class CreditCardProducer {
//
//    private static final String TOPIC = "credit-card-topic";
//
//    private final KafkaTemplate<String, String> kafkaTemplate;
//
//    public CreditCardProducer(KafkaTemplate<String, String> kafkaTemplate) {
//        this.kafkaTemplate = kafkaTemplate;
//    }
//
//    public void sendMessage(String message) {
//        System.out.println("📤 Sending message to Kafka: " + message);
//        kafkaTemplate.send(TOPIC, message);
//    }
//}