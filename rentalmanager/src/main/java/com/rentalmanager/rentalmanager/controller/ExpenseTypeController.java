package com.rentalmanager.rentalmanager.controller;

import com.rentalmanager.rentalmanager.entity.ExpenseType;
import com.rentalmanager.rentalmanager.service.ExpenseTypeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expense-types")
public class ExpenseTypeController {

    private final ExpenseTypeService expenseTypeService;

    public ExpenseTypeController(ExpenseTypeService expenseTypeService) {
        this.expenseTypeService = expenseTypeService;
    }

    @PostMapping
    public ResponseEntity<ExpenseType> createExpenseType(@RequestBody ExpenseType expenseType) {
        ExpenseType createdExpenseType = expenseTypeService.createExpenseType(expenseType);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdExpenseType);
    }

    @GetMapping("/{id}")
    public ExpenseType getExpenseType(@PathVariable Long id) {
        return expenseTypeService.getExpenseTypeById(id);
    }

    @GetMapping
    public List<ExpenseType> getAllExpenseTypes() {
        return expenseTypeService.getAllExpenseTypes();
    }

    @PutMapping("/{id}")
    public ExpenseType updateExpenseType(@PathVariable Long id, @RequestBody ExpenseType expenseType) {
        return expenseTypeService.updateExpenseType(id, expenseType);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpenseType(@PathVariable Long id) {
        expenseTypeService.deleteExpenseType(id);
        return ResponseEntity.noContent().build();
    }
}

