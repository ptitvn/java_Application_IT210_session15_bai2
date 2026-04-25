package com.example.bai2;

import com.example.bai2.entity.Order;
import com.example.bai2.repository.OrderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Bai2Application {

    public static void main(String[] args) {
        SpringApplication.run(Bai2Application.class, args);
    }

    @Bean
    CommandLineRunner initData(OrderRepository orderRepository) {
        return args -> {
            orderRepository.save(new Order(null, "PROCESSING"));
            orderRepository.save(new Order(null, "PROCESSING"));
            orderRepository.save(new Order(null, "DELIVERED"));
        };
    }
}
