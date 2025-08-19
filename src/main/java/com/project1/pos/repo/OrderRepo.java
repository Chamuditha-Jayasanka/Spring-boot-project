package com.project1.pos.repo;

import com.project1.pos.Entity.Item;
import com.project1.pos.Entity.Order;
import com.project1.pos.dto.queryinterfaces.OrderDetailInterface;
import com.project1.pos.dto.response.ResponseOrderDetailsDTO;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@EnableJpaRepositories
public interface OrderRepo extends JpaRepository<Order,Integer> {

    @Query(value = "select c.customer_name as customerName, c.address as customerAddress, " +
            "c.contact_number as contactNumber , o.date as date , o.total as total from customer c, orders o where o.active_state = ?1 " +
            "and c.customer_id = o.customer_id",nativeQuery = true)
    List<OrderDetailInterface> getAllOrderDetails(boolean status, Pageable pageable);

    @Query(value = "select count(*) from customer c,orders o where o.active_state = ?1 and c.customer_id = o.customer_id",nativeQuery = true)
    long countAllOrderDetails(boolean status);
}
