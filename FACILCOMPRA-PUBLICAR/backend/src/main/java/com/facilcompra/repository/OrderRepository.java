package com.facilcompra.repository;
import com.facilcompra.model.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface OrderRepository extends JpaRepository<CustomerOrder,Long> { List<CustomerOrder> findAllByCustomerEmailIgnoreCaseOrderByCreatedAtDesc(String email); }
