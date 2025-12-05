package com.rentalmanager.rentalmanager.service;

import com.rentalmanager.rentalmanager.entity.Expense;
import java.util.List;

public interface ExpenseService {
    Expense createExpense(Expense expense);
    Expense getExpenseById(Long id);
    List<Expense> getAllExpenses();
    Expense updateExpense(Long id, Expense expense);
    void deleteExpense(Long id);
}

