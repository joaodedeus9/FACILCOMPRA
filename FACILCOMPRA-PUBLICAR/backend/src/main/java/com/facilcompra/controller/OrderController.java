package com.facilcompra.controller;

import com.facilcompra.model.CustomerOrder;
import com.facilcompra.repository.OrderRepository;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/orders")
public class OrderController {
    private final OrderRepository repository;
    public OrderController(OrderRepository repository){this.repository=repository;}
    @GetMapping public List<CustomerOrder> all(Authentication authentication){
        boolean admin=authentication.getAuthorities().stream().anyMatch(a->a.getAuthority().equals("ROLE_ADMIN"));
        return admin?repository.findAll():repository.findAllByCustomerEmailIgnoreCaseOrderByCreatedAtDesc(authentication.getName());
    }
    @PostMapping public CustomerOrder create(@RequestBody CustomerOrder order,Authentication authentication){order.setId(null);order.setCustomerEmail(authentication.getName());order.setStatus("RECEBIDO");return repository.save(order);}
    @PatchMapping("/{id}/status") public CustomerOrder status(@PathVariable Long id,@RequestBody StatusRequest request){
        CustomerOrder order=repository.findById(id).orElseThrow();order.setStatus(request.status());return repository.save(order);
    }
    public record StatusRequest(String status) {}
}
