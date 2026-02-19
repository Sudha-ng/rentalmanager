package com.rentalmanager.rentalmanager.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CreateExpenseRequest {
    private Long expenseTypeId;
    private Long propertyId;
    private BigDecimal amount;
    private String description;
    private LocalDate expenseDate;

    public CreateExpenseRequest() {}

    public Long getExpenseTypeId() { return expenseTypeId; }
    public void setExpenseTypeId(Long expenseTypeId) { this.expenseTypeId = expenseTypeId; }

    public Long getPropertyId() { return propertyId; }
    public void setPropertyId(Long propertyId) { this.propertyId = propertyId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getExpenseDate() { return expenseDate; }
    public void setExpenseDate(LocalDate expenseDate) { this.expenseDate = expenseDate; }
}
