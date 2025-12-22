package com.example.PreSigningService.kafka;


import com.example.PreSigningService.model.MetaData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PreSigningUrlConsumer {

    @KafkaListener(
            topics = "presign-metadata",
            groupId = "presign-consumer-group"
    )
    public void consume(MetaData metaData) {
        log.info("Received metadata event for presigning: {}", metaData);

    }
}
