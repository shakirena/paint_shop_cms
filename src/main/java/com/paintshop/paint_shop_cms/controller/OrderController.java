package com.paintshop.paint_shop_cms.controller;

import com.paintshop.paint_shop_cms.model.Order;
import com.paintshop.paint_shop_cms.repository.CustomerRepository;
import com.paintshop.paint_shop_cms.repository.OrderRepository;
import com.paintshop.paint_shop_cms.repository.UserRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;

    public OrderController(OrderRepository orderRepository,
                           CustomerRepository customerRepository,
                           UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.userRepository = userRepository;
    }

    // GET /orders — all roles can view list
    @GetMapping
    public String list(Model model) {
        model.addAttribute("orders", orderRepository.findAll());
        return "orders";
    }

    // GET /orders/{id} — view detail
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("order", orderRepository.findById(id).orElseThrow());
        return "order-detail";
    }

    // GET /orders/new — ADMIN and MANAGER only
    @GetMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public String newForm(Model model) {
        model.addAttribute("order", new Order());
        model.addAttribute("customers", customerRepository.findAll());
        model.addAttribute("users", userRepository.findAll());
        return "order-form";
    }

    // POST /orders — ADMIN and MANAGER only
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public String create(@ModelAttribute Order order) {
        order.setCreatedAt(LocalDateTime.now());
        orderRepository.save(order);
        return "redirect:/orders";
    }

    // GET /orders/{id}/edit — ADMIN and MANAGER only
    @GetMapping("/{id}/edit")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("order", orderRepository.findById(id).orElseThrow());
        model.addAttribute("customers", customerRepository.findAll());
        model.addAttribute("users", userRepository.findAll());
        return "order-form";
    }

    // POST /orders/{id}/edit — ADMIN and MANAGER only
    @PostMapping("/{id}/edit")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public String update(@PathVariable Long id, @ModelAttribute Order order) {
        Order existing = orderRepository.findById(id).orElseThrow();
        existing.setTitle(order.getTitle());
        existing.setDescription(order.getDescription());
        existing.setCustomer(order.getCustomer());
        existing.setUser(order.getUser());
        orderRepository.save(existing);
        return "redirect:/orders";
    }

    // GET /orders/{id}/delete — ADMIN and MANAGER only
    @GetMapping("/{id}/delete")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public String delete(@PathVariable Long id) {
        orderRepository.deleteById(id);
        return "redirect:/orders";
    }
}
