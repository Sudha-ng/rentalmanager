package com.rentalmanager.rentalmanager.service;

import com.rentalmanager.rentalmanager.entity.ExpenseType;
import java.util.List;

public interface ExpenseTypeService {
    ExpenseType createExpenseType(ExpenseType expenseType);
    ExpenseType getExpenseTypeById(Long id);
    List<ExpenseType> getAllExpenseTypes();
    ExpenseType updateExpenseType(Long id, ExpenseType expenseType);
    void deleteExpenseType(Long id);
}

