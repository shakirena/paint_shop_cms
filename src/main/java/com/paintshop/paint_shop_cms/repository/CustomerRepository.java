package com.paintshop.paint_shop_cms.repository;

import com.paintshop.paint_shop_cms.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}