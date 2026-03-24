package com.example.kafka_consumer_example.consumer;
import com.example.kafka_consumer_example.dto.Customer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessageListener {

    Logger log = LoggerFactory.getLogger(KafkaMessageListener.class);

//    @KafkaListener(topics = "topic",groupId = "jt-group")
//    public void consumeEvents(Customer customer) {
//        log.info("consumer consume the events {} ", customer.toString());
//    }

    @KafkaListener(topics = "topic",groupId = "jt-group",topicPartitions = {@TopicPartition(topic = "topic",
    partitions = {"2"})})
    public void consumeEvents(String customer) {
        log.info("consumer consume the events {} ", customer.toString());
    }
//
//    @KafkaListener(topics = "demo-2", groupId = "jt-group-new")
//    public void consume03(String message){
//        logger.info("Consumer3 consume the message {}", message);
//    }
//
//    @KafkaListener(topics = "demo-2", groupId = "jt-group-new")
//    public void consume04(String message){
//        logger.info("Consumer4 consume the message {}", message);
//    }
}
