package com.rentalmanager.rentalmanager.repository;

import com.rentalmanager.rentalmanager.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
}

