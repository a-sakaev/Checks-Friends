package dev.aidar.checksandfriends.repository;

import dev.aidar.checksandfriends.model.ConsumptionMark;
import dev.aidar.checksandfriends.model.ProductItem;
import dev.aidar.checksandfriends.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConsumptionMarkRepository extends JpaRepository<ConsumptionMark, Long> {
    Optional<ConsumptionMark> findByProductAndUser(ProductItem product, User user);
    List<ConsumptionMark> findByProductAndConsumedTrue(ProductItem product);
    int countByProductAndConsumedTrue(ProductItem product);
}
