package com.ra.service;

import java.util.List;

public interface StatisticService {
    Double getRevenue(int month, int year);

    Integer getTotalProductsSold(int month, int year);

    List<Object[]> getBestSellingProducts(int month, int year);
}
