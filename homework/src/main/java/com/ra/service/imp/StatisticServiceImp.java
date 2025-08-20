package com.ra.service.imp;

import com.ra.repository.OrderDetailsRepository;
import com.ra.repository.OrderRepository;
import com.ra.service.StatisticService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class StatisticServiceImp implements StatisticService {
    private final OrderRepository orderRepository;
    private final OrderDetailsRepository orderDetailsRepository;

    public StatisticServiceImp(OrderRepository orderRepository, OrderDetailsRepository orderDetailsRepository) {
        this.orderRepository = orderRepository;
        this.orderDetailsRepository = orderDetailsRepository;
    }


    @Override
    public Double getRevenue(int month, int year) {
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());

        return orderRepository.findTotalRevenue(start.atStartOfDay(), end.atTime(23, 59, 59))
                .orElse(0.0);
    }

    @Override
    public Integer getTotalProductsSold(int month, int year) {
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());

        return orderDetailsRepository.findTotalProductSold(start.atStartOfDay(), end.atTime(23, 59, 59))
                .orElse(0);
    }

    @Override
    public List<Object[]> getBestSellingProducts(int month, int year) {
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());

        return orderDetailsRepository.findBestSellingProduct(start.atStartOfDay(), end.atTime(23, 59, 59));
    }
}
