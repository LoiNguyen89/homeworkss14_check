package com.ra.repository;

import com.ra.model.OrderDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface OrderDetailsRepository extends JpaRepository<OrderDetails, Long> {
    @Query("select sum(o.quantity) from OrderDetails o where o.order.createdDate between :start and :end")
    Optional<Integer> findTotalProductSold(@Param("start") LocalDateTime start,
                                           @Param("end") LocalDateTime end);

    @Query("select od.product.productName, sum(od.quantity) as totalSold" +
            " from OrderDetails od where od.order.createdDate" +
            " between :start and :end" +
            " group by od.product.productName" +
            " order by totalSold DESC")
    List<Object[]> findBestSellingProduct(@Param("start") LocalDateTime start,
                                          @Param("end") LocalDateTime end);
}
