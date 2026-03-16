package com.pp.cs.sales.orders.api;

import com.pp.cs.sales.orders.dto.OrderReqDto;
import com.pp.cs.sales.orders.entity.OrderEntity;
import com.pp.cs.sales.orders.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/sales/quotes/v1/", produces = "application/json")
public class OrdersController {

    @Autowired
    private OrdersService ordersService;

    @PostMapping(path = "/create/orders")
    public ResponseEntity<OrderEntity> createOrder(@RequestBody OrderReqDto reqDto){
        return ResponseEntity.ok(this.ordersService.createOrder(reqDto));
    }

}
