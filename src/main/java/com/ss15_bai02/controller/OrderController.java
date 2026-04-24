package com.ss15_bai02.controller;

import com.ss15_bai02.repository.OrderRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class OrderController {

    private final OrderRepository repository;

    public OrderController(OrderRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("orders", repository.findAll());
        return "orders";
    }

    @PostMapping("/cancel")
    public String cancelOrder(@RequestParam Long orderId, Model model) {

        String message;

        if (orderId <= 0) {
            message = "Mã đơn hàng không hợp lệ!";
        } else {
            int updated = repository.cancelFraudulentOrder(orderId);

            if (updated > 0) {
                message = "Hủy đơn hàng thành công!";
            } else {
                message = "Không thể hủy: Đơn không tồn tại hoặc đã giao thành công.";
            }
        }

        model.addAttribute("message", message);
        model.addAttribute("orders", repository.findAll());

        return "orders";
    }
}