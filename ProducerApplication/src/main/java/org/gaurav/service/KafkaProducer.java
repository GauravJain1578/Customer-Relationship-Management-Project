package org.gaurav.service;

import org.gaurav.pojo.StockPriceResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {
    private final KafkaTemplate<String, StockPriceResponse> kafkaTemplate;

//   @Value("${kafka.topic.name}")
    private String topic;
//
//    public KafkaProducer( KafkaTemplate<String, StockPriceResponse> kafkaTemplate) {
//        this.kafkaTemplate = kafkaTemplate;
//    }
public KafkaProducer(KafkaTemplate<String, StockPriceResponse> kafkaTemplate,
                     @Value("${kafka.topic.name}") String topic) {
    this.kafkaTemplate = kafkaTemplate;
    this.topic = topic;
}

    public void sendMessage(String key, StockPriceResponse response) {
        kafkaTemplate.send(topic, key, response);
        System.out.println("Sent message: " + response + " with key: " + key);
    }
}
