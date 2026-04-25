package com.example.bai2.controller;

import com.example.bai2.entity.Order;
import com.example.bai2.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @GetMapping("/orders")
    public String listOrders(Model model) {
        model.addAttribute("orders", orderRepository.findAll());
        return "orders";
    }

    @PostMapping("/orders/cancel")
    public String cancelOrder(@RequestParam Long orderId, Model model) {
        // Edge case: orderId âm
        if (orderId <= 0) {
            model.addAttribute("message", "Mã đơn hàng không hợp lệ!");
            model.addAttribute("orders", orderRepository.findAll());
            return "orders";
        }

        Order order = orderRepository.findById(orderId).orElse(null);
        if (order == null) {
            model.addAttribute("message", "Không tìm thấy đơn hàng!");
        } else if ("DELIVERED".equals(order.getStatus())) {
            model.addAttribute("message", "Đơn hàng đã giao, không thể hủy!");
        } else {
            int updated = orderRepository.cancelFraudulentOrder(orderId);
            if (updated > 0) {
                model.addAttribute("message", "Hủy đơn hàng thành công!");
            } else {
                model.addAttribute("message", "Hủy thất bại!");
            }
        }

        model.addAttribute("orders", orderRepository.findAll());
        return "orders";
    }
}
