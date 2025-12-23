package com.example.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "presignurl")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PreSignedUrlEntity {

    @Id
    private String documentId;

    @Column(length = 2000)
    private String url;

    private Instant expiresAt;
}

