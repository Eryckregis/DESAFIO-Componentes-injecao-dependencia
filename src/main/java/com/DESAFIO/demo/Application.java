package com.DESAFIO.demo;

import com.DESAFIO.demo.model.Order;
import com.DESAFIO.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.util.Scanner;

@SpringBootApplication
@ComponentScan({"com.DESAFIO.demo"})
public class Application implements CommandLineRunner {

    @Autowired
    private OrderService orderService;

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        Scanner sc = new Scanner(System.in);

        int code = sc.nextInt();
        double basic = sc.nextDouble();
        double discount = sc.nextDouble();

        Order order = new Order(code, basic, discount);

        System.out.println("Pedido codigo " + code);
        System.out.printf("Valor total: R$ %.2f ", orderService.total(order) );

        sc.close();
    }

}




