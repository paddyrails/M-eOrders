package com.pp.cs.sales.orders.service;

import com.pp.cs.sales.orders.dto.OrderReqDto;
import com.pp.cs.sales.orders.entity.OrderEntity;

public interface OrdersService {

    public OrderEntity createOrder(OrderReqDto reqDto);
}
