package com.carconnect.car.model;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateCarReq {
	
    @NotNull
    private Long customerId;
    
    private String carName;
    
    private String carType;
    
    private String carVariant;
    
    private String carCompany;
    
    private Double cost;
    
}