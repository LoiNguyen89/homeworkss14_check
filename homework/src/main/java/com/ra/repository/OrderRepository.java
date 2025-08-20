package com.ra.repository;

import com.ra.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("select sum(o.totalMoney) from Order o where o.createdDate between :start and :end")
    Optional<Double> findTotalRevenue(@Param("start") LocalDateTime start,
                                      @Param("end") LocalDateTime end);
}
