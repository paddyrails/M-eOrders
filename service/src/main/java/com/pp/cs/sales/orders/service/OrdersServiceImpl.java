package com.pp.cs.sales.orders.service;

import com.pp.cs.sales.orders.dao.OrdersDao;
import com.pp.cs.sales.orders.dto.OrderReqDto;
import com.pp.cs.sales.orders.entity.OrderEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrdersServiceImpl implements OrdersService{

    @Autowired
    private OrdersDao ordersDao;

    @Override
    public OrderEntity createOrder(OrderReqDto reqDto) {
        OrderEntity entity = new OrderEntity();
        entity.setId(UUID.randomUUID().toString());
        entity.setQuoteId(reqDto.getQuoteId());
        this.ordersDao.save(entity);

        return entity;
    }
}
