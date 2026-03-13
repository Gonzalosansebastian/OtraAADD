package com.gonzalo.backend.services;

import com.gonzalo.backend.model.KafkaMessage;
import com.gonzalo.backend.repository.KafkaMessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaMessageService {

    private final KafkaMessageRepository kafkaMessageRepository;

    @Transactional
    public KafkaMessage saveMessage(String content, int partition, long offset) {
        KafkaMessage msg = new KafkaMessage();
        msg.setContent(content);
        msg.setReceivedAt(LocalDateTime.now());
        msg.setPartition(partition);
        msg.setOffset(offset);

        KafkaMessage saved = kafkaMessageRepository.save(msg);
        log.info("Mensaje persistido en BD | id={} | partition={} | offset={}",
                saved.getId(), partition, offset);
        return saved;
    }
}