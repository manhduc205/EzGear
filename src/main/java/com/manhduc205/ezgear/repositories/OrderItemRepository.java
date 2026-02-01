package com.manhduc205.ezgear.repositories;

import com.manhduc205.ezgear.models.order.OrderItem;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    @Query("SELECT oi FROM OrderItem oi WHERE oi.order.id = :orderId AND oi.skuId = :skuId")
    Optional<OrderItem> findByOrderIdAndSkuId(@Param("orderId") Long orderId, @Param("skuId") Long skuId);

}
