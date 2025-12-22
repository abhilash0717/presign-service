package com.example.kafka;


import com.example.model.MetaData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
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
