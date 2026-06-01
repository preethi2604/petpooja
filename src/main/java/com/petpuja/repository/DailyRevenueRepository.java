package com.petpuja.repository;

import com.petpuja.model.DailyRevenue;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface DailyRevenueRepository
        extends JpaRepository<DailyRevenue, Long> {

    DailyRevenue findByRevenueDate(
            LocalDate revenueDate);
}