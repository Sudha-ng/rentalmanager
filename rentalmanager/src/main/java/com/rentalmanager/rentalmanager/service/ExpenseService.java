package com.rentalmanager.rentalmanager.service;

import com.rentalmanager.rentalmanager.dto.CreateExpenseRequest;
import com.rentalmanager.rentalmanager.entity.Expense;
import com.rentalmanager.rentalmanager.entity.ExpenseType;
import com.rentalmanager.rentalmanager.repository.ExpenseRepository;
import com.rentalmanager.rentalmanager.repository.ExpenseTypeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final ExpenseTypeRepository expenseTypeRepository;

    public ExpenseService(ExpenseRepository expenseRepository,
                          ExpenseTypeRepository expenseTypeRepository) {
        this.expenseRepository = expenseRepository;
        this.expenseTypeRepository = expenseTypeRepository;
    }

    // =========================
    // GET ALL
    // =========================
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    // =========================
    // CREATE
    // =========================
    public Expense createExpense(CreateExpenseRequest request) {

        ExpenseType expenseType = expenseTypeRepository.findById(request.getExpenseTypeId())
                .orElseThrow(() -> new RuntimeException("ExpenseType not found"));

        Expense expense = new Expense();
        expense.setExpenseType(expenseType);
        expense.setPropertyId(request.getPropertyId());
        expense.setAmount(request.getAmount());
        expense.setDescription(request.getDescription());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setCreatedAt(LocalDateTime.now());
        expense.setUpdatedAt(LocalDateTime.now());

        return expenseRepository.save(expense);
    }

    // =========================
    // UPDATE
    // =========================
    public Expense updateExpense(Long id, CreateExpenseRequest request) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        ExpenseType expenseType = expenseTypeRepository.findById(request.getExpenseTypeId())
                .orElseThrow(() -> new RuntimeException("ExpenseType not found"));

        expense.setExpenseType(expenseType);
        expense.setPropertyId(request.getPropertyId());
        expense.setAmount(request.getAmount());
        expense.setDescription(request.getDescription());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setUpdatedAt(LocalDateTime.now());

        return expenseRepository.save(expense);
    }

    // =========================
    // DELETE
    // =========================
    public void deleteExpense(Long id) {

        if (!expenseRepository.existsById(id)) {
            throw new RuntimeException("Expense not found");
        }

        expenseRepository.deleteById(id);
    }
}
