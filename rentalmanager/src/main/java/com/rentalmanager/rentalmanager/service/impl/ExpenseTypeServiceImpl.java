package com.rentalmanager.rentalmanager.service.impl;

import com.rentalmanager.rentalmanager.entity.ExpenseType;
import com.rentalmanager.rentalmanager.repository.ExpenseTypeRepository;
import com.rentalmanager.rentalmanager.service.ExpenseTypeService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ExpenseTypeServiceImpl implements ExpenseTypeService {

    private final ExpenseTypeRepository expenseTypeRepository;

    public ExpenseTypeServiceImpl(ExpenseTypeRepository expenseTypeRepository) {
        this.expenseTypeRepository = expenseTypeRepository;
    }

    @Override
    public ExpenseType createExpenseType(ExpenseType expenseType) {
        expenseType.setCreatedAt(LocalDateTime.now());
        expenseType.setUpdatedAt(LocalDateTime.now());
        return expenseTypeRepository.save(expenseType);
    }

    @Override
    @Transactional(readOnly = true)
    public ExpenseType getExpenseTypeById(Long id) {
        return expenseTypeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ExpenseType not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExpenseType> getAllExpenseTypes() {
        return expenseTypeRepository.findAll();
    }

    @Override
    public ExpenseType updateExpenseType(Long id, ExpenseType expenseType) {
        ExpenseType existingExpenseType = getExpenseTypeById(id);
        existingExpenseType.setTypeName(expenseType.getTypeName());
        existingExpenseType.setDescription(expenseType.getDescription());
        existingExpenseType.setUpdatedAt(LocalDateTime.now());
        return expenseTypeRepository.save(existingExpenseType);
    }

    @Override
    public void deleteExpenseType(Long id) {
        if (!expenseTypeRepository.existsById(id)) {
            throw new EntityNotFoundException("ExpenseType not found with id: " + id);
        }
        expenseTypeRepository.deleteById(id);
    }
}

