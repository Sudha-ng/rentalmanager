package com.rentalmanager.rentalmanager.repository;

import com.rentalmanager.rentalmanager.entity.ExpenseType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseTypeRepository extends JpaRepository<ExpenseType, Long> {
}

