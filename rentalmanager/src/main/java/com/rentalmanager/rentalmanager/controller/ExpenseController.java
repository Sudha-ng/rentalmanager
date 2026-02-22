package com.rentalmanager.rentalmanager.controller;

import com.rentalmanager.rentalmanager.dto.CreateExpenseRequest;
import com.rentalmanager.rentalmanager.dto.ExpenseDto;
import com.rentalmanager.rentalmanager.entity.Expense;
import com.rentalmanager.rentalmanager.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    // ===============================
    // GET ALL
    // ===============================
    @GetMapping
    public List<ExpenseDto> getAllExpenses() {
        return expenseService.getAllExpenses()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // ===============================
    // CREATE
    // ===============================
    @PostMapping
    public ExpenseDto createExpense(@RequestBody CreateExpenseRequest request) {
        Expense expense = expenseService.createExpense(request);
        return toDto(expense);
    }

    // ===============================
    // UPDATE
    // ===============================
    @PutMapping("/{id}")
    public ExpenseDto updateExpense(
            @PathVariable Long id,
            @RequestBody CreateExpenseRequest request) {

        Expense updated = expenseService.updateExpense(id, request);
        return toDto(updated);
    }

    // ===============================
    // DELETE
    // ===============================
    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
    }

    // ===============================
    // ENTITY → DTO CONVERSION
    // ===============================
    private ExpenseDto toDto(Expense expense) {

        ExpenseDto dto = new ExpenseDto();

        dto.setId(expense.getId());
        dto.setPropertyId(expense.getPropertyId());
        dto.setAmount(expense.getAmount());
        dto.setDescription(expense.getDescription());
        dto.setExpenseDate(expense.getExpenseDate());
        dto.setCreatedAt(expense.getCreatedAt());
        dto.setUpdatedAt(expense.getUpdatedAt());

        dto.setExpenseTypeId(expense.getExpenseType().getId());
        dto.setExpenseTypeName(expense.getExpenseType().getTypeName());

        return dto;
    }
}
