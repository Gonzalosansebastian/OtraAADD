package com.gonzalo.backend.listeners;

import com.gonzalo.backend.services.KafkaMessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;

@Log4j2
@Component
@RequiredArgsConstructor
public class StrConsumerListener {

    private final KafkaMessageService kafkaMessageService;

    @KafkaListener(groupId = "group-1",
            topicPartitions = @TopicPartition(topic = "str-topic", partitions = {"0"}),
            containerFactory = "validMessageContainerFactory")
    public void listener1(ConsumerRecord<String, String> record) {
        log.info("LISTENER1 ::: Recibiendo un mensaje {}", record.value());
        kafkaMessageService.saveMessage(record.value(), record.partition(), record.offset());
    }

    @KafkaListener(groupId = "group-1",
            topicPartitions = @TopicPartition(topic = "str-topic", partitions = {"1"}),
            containerFactory = "validMessageContainerFactory")
    public void listener2(ConsumerRecord<String, String> record) {
        log.info("LISTENER2 ::: Recibiendo un mensaje {}", record.value());
        kafkaMessageService.saveMessage(record.value(), record.partition(), record.offset());
    }

    @KafkaListener(groupId = "group-2",
            topics = "str-topic",
            containerFactory = "validMessageContainerFactory")
    public void listener3(ConsumerRecord<String, String> record) {
        log.info("LISTENER3 ::: Recibiendo un mensaje {}", record.value());
        kafkaMessageService.saveMessage(record.value(), record.partition(), record.offset());
    }
}