package com.carconnect.car.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import com.carconnect.car.model.CreateCarReq;
import com.carconnect.car.entity.Car;
import com.carconnect.car.model.Response;
import com.carconnect.car.service.CarService;

@RestController
@RequestMapping("/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService service) {
        this.carService = service;
    }

    @PostMapping("/addCar")
    public ResponseEntity<Response> addCar(@Valid @RequestBody CreateCarReq req) {
        try {
            carService.addCar(req);
            return ResponseEntity.ok(new Response("✅ Car added successfully", "200"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new Response("⚠️ " + e.getMessage(), "400"));
        }
    }

    @GetMapping("/getAllCars")
    public List<Car> getAll() {
        return carService.getAllCars();
    }

    @GetMapping("/getCarByCustId/{customerId}")
    public List<Car> getByCustomer(@PathVariable Long customerId) {
        return carService.getCarsByCustomerId(customerId);
    }
}