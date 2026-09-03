package org.accountservice.repository;

import org.accountservice.entity.ProcessedOperationEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProcessedOperationRepository extends JpaRepository<ProcessedOperationEntity, Long> {

    boolean existsByOperationId(String operationId);
}
