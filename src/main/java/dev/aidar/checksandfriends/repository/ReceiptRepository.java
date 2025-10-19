package dev.aidar.checksandfriends.repository;

import dev.aidar.checksandfriends.model.Receipt;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReceiptRepository extends JpaRepository<Receipt, Long> {
}
