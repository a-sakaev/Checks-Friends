package dev.aidar.checksandfriends.repository;

import dev.aidar.checksandfriends.model.ProductItem;
import dev.aidar.checksandfriends.model.Receipt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {
    List<ProductItem> findByReceipt(Receipt receipt);
}
