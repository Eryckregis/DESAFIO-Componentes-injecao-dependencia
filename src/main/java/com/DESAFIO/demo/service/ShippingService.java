package com.DESAFIO.demo.service;

import com.DESAFIO.demo.model.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public Double shipping(Order order) {
        if (order.getBasic() < 100) return 20.00;
        if (order.getBasic() <= 200) return 12.00;

        return 0.0;

    }
}