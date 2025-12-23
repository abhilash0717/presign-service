package com.example.kafka;


import com.example.entity.PreSignedUrlEntity;
import com.example.model.MetaData;
import com.example.repository.PreSignedUrlRepository;
import com.example.service.PreSignedUrlService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@RequiredArgsConstructor
@Slf4j
public class PreSigningUrlConsumer {

    private final PreSignedUrlService preSignedUrlService;
    private final PreSignedUrlRepository repository;

    @KafkaListener(
            topics = "presign-metadata",
            groupId = "presign-consumer-group"
    )
    public void consume(MetaData metaData) {
        log.info("Received metadata event for presigning: {}", metaData);

        String objectName = metaData.getDocumentId();

        String presignedUrl =
                preSignedUrlService.generateUploadUrl(objectName);

        repository.save(
                PreSignedUrlEntity.builder()
                        .documentId(metaData.getDocumentId())
                        .url(presignedUrl)
                        .expiresAt(Instant.now().plusSeconds(600))
                        .build()
        );

        log.info("Presigned URL generated and stored");
    }
}
