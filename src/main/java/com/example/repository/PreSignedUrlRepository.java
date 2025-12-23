package com.example.repository;

import com.example.entity.PreSignedUrlEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PreSignedUrlRepository
        extends JpaRepository<PreSignedUrlEntity, String> {

    Optional<PreSignedUrlEntity> findByDocumentId(String documentId);
}
