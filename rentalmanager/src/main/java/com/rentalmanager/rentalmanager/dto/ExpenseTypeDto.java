package com.rentalmanager.rentalmanager.dto;

public class ExpenseTypeDto {
    private Long id;
    private String typeName;
    private String description;

    public ExpenseTypeDto() {}

    public ExpenseTypeDto(Long id, String typeName, String description) {
        this.id = id;
        this.typeName = typeName;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTypeName() { return typeName; }
    public void setTypeName(String typeName) { this.typeName = typeName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
