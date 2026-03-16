package com.pp.cs.sales.orders.dao;

import com.pp.cs.sales.orders.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdersDao extends JpaRepository<OrderEntity, String> {
}
