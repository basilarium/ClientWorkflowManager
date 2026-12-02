package com.workflow.model;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class Commission {

    private Long id;

    @NotBlank(message = "Client name is required")
    private String clientName;

    @NotBlank(message = "Description cannot be empty")
    private String artDescription;

    
    @NotNull(message = "Price is required")
    private Double price;

    @Future(message = "Due date must be in the future")
    private LocalDate dueDate;

    private String currentStage = "Idea"; 
    private boolean depositVerified = false;

    private String currentStage = "Ready"; // default stage when a new commission is created
    private boolean depositVerified = false;

    // constructor
    public Commission() {}

    // getters + setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getClientName() { return clientName; }
    public void setClientName(String clientName) { this.clientName = clientName; }
    
    public String getArtDescription() { return artDescription; }
    public void setArtDescription(String artDescription) { this.artDescription = artDescription; }
    
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    
    public String getCurrentStage() { return currentStage; }
    public void setCurrentStage(String currentStage) { this.currentStage = currentStage; }
    
    public boolean isDepositVerified() { return depositVerified; }
    public void setDepositVerified(boolean depositVerified) { this.depositVerified = depositVerified; }
} 