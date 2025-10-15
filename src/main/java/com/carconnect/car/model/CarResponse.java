package com.carconnect.car.model;


import lombok.Data;

@Data
public class CarResponse {
	
    private Long carId;
    
    private Long customerId;
    
    private String carName;
    
    private String carType;
    
    private String carVariant;
    
    private String carCompany;
    
    private Double cost;
    
}
