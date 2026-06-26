package com.paintshop.paint_shop_cms.repository;

import com.paintshop.paint_shop_cms.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}