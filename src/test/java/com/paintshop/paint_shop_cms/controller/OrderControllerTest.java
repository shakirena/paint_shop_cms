package com.paintshop.paint_shop_cms.controller;

import com.paintshop.paint_shop_cms.model.Customer;
import com.paintshop.paint_shop_cms.model.Order;
import com.paintshop.paint_shop_cms.model.User;
import com.paintshop.paint_shop_cms.repository.CustomerRepository;
import com.paintshop.paint_shop_cms.repository.OrderRepository;
import com.paintshop.paint_shop_cms.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.core.NestedExceptionUtils;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
@Import(OrderControllerTest.MethodSecurityConfig.class)
class OrderControllerTest {

    // Enables @PreAuthorize handling in the @WebMvcTest slice while keeping
    // the default test security that honours @WithMockUser.
    @TestConfiguration
    @EnableMethodSecurity
    static class MethodSecurityConfig {
    }

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    OrderRepository orderRepository;

    @MockitoBean
    CustomerRepository customerRepository;

    @MockitoBean
    UserRepository userRepository;

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldListOrders() throws Exception {
        Customer customer = new Customer("Иван Иванов", "123", "ул. Ленина", "");
        User user = new User("admin", "pass", "admin", "ADMIN");
        Order order = new Order("Покраска авто", "Описание", LocalDateTime.now(), customer, user);
        when(orderRepository.findAll()).thenReturn(List.of(order));

        mockMvc.perform(get("/orders"))
                .andExpect(status().isOk())
                .andExpect(view().name("orders"))
                .andExpect(model().attributeExists("orders"));
    }

    @Test
    @WithMockUser(roles = "MECHANIC")
    void mechanicCanViewOrderList() throws Exception {
        when(orderRepository.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/orders"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldShowNewOrderForm() throws Exception {
        when(customerRepository.findAll()).thenReturn(List.of());
        when(userRepository.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/orders/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("order-form"))
                .andExpect(model().attributeExists("order", "customers", "users"));
    }

    @Test
    @WithMockUser(roles = "MECHANIC")
    void mechanicCannotAccessNewOrderForm() {
        Throwable thrown = assertThrows(Throwable.class,
                () -> mockMvc.perform(get("/orders/new")));
        assertInstanceOf(AuthorizationDeniedException.class,
                NestedExceptionUtils.getMostSpecificCause(thrown));
    }

    @Test
    @WithMockUser(roles = "MANAGER")
    void shouldCreateOrder() throws Exception {
        when(customerRepository.findAll()).thenReturn(List.of());
        when(userRepository.findAll()).thenReturn(List.of());
        when(orderRepository.save(any())).thenReturn(new Order());

        mockMvc.perform(post("/orders").with(csrf())
                        .param("title", "Новый заказ")
                        .param("customer.id", "1")
                        .param("user.id", "1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/orders"));
    }

    @Test
    @WithMockUser(roles = "MECHANIC")
    void mechanicCannotCreateOrder() {
        Throwable thrown = assertThrows(Throwable.class,
                () -> mockMvc.perform(post("/orders").with(csrf())
                        .param("title", "Заказ")));
        assertInstanceOf(AuthorizationDeniedException.class,
                NestedExceptionUtils.getMostSpecificCause(thrown));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldShowEditForm() throws Exception {
        Customer customer = new Customer("Тест", "", "", "");
        User user = new User("u", "p", "u", "ADMIN");
        Order order = new Order("Заказ", "Описание", LocalDateTime.now(), customer, user);
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(customerRepository.findAll()).thenReturn(List.of());
        when(userRepository.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/orders/1/edit"))
                .andExpect(status().isOk())
                .andExpect(view().name("order-form"))
                .andExpect(model().attributeExists("order", "customers", "users"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldDeleteOrder() throws Exception {
        mockMvc.perform(get("/orders/1/delete"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/orders"));
        verify(orderRepository).deleteById(1L);
    }

    @Test
    @WithMockUser(roles = "MECHANIC")
    void mechanicCannotDeleteOrder() {
        Throwable thrown = assertThrows(Throwable.class,
                () -> mockMvc.perform(get("/orders/1/delete")));
        assertInstanceOf(AuthorizationDeniedException.class,
                NestedExceptionUtils.getMostSpecificCause(thrown));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldViewOrderDetail() throws Exception {
        Customer customer = new Customer("Клиент", "", "", "");
        User user = new User("u", "p", "u", "ADMIN");
        Order order = new Order("Заказ", "Описание", LocalDateTime.now(), customer, user);
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        mockMvc.perform(get("/orders/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("order-detail"))
                .andExpect(model().attributeExists("order"));
    }
}
