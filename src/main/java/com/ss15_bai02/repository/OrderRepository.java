package com.ss15_bai02.repository;

import com.ss15_bai02.model.Order;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Modifying
    @Transactional
    @Query("""
            UPDATE Order o
            SET o.status = 'CANCELLED'
            WHERE o.id = :orderId
            AND o.status <> 'DELIVERED'
           """)
    int cancelFraudulentOrder(@Param("orderId") Long orderId);

    Optional<Order> findById(Long id);
}
