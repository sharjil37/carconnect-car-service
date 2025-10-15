package com.carconnect.car.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.carconnect.car.model.CreateCarReq;
import com.carconnect.car.entity.Car;
import com.carconnect.car.repo.CarsRepo;


@Service
@Transactional
public class CarService {

    private final CarsRepo carRepository;
    
    private final RestTemplate restTemplate;
    // e.g. http://localhost:8081/customers
    @Value("${customer.service.url:http://localhost:8081/customers}")
    private String customerServiceUrl;

    public CarService(CarsRepo carRepository, RestTemplate restTemplate) {
        this.carRepository = carRepository;
        this.restTemplate = restTemplate;
    }

    private void validateCustomerExists(Long customerId) {
        // Use exchange so we can inspect status without exceptions if desired
        String url = customerServiceUrl + "/getCustomerById/" + customerId; // expects GET /customers/{id}
        try {
            ResponseEntity<Void> response = restTemplate.exchange(
                url, HttpMethod.GET, null, Void.class);

            if (!response.getStatusCode().is2xxSuccessful()) {
                throw new RuntimeException("Customer service returned: " + response.getStatusCode());
            }
        } catch (HttpClientErrorException.NotFound e) {
            throw new IllegalArgumentException("Customer id " + customerId + " not found");
        } catch (ResourceAccessException e) {
            // connection refused / timeout
            throw new IllegalStateException("Customer service unavailable: " + e.getMessage());
        } catch (HttpClientErrorException e) {
            // other 4xx errors
            throw new RuntimeException("Customer service error: " + e.getStatusCode());
        } catch (RestClientException e) {
            // fallback generic error
            throw new RuntimeException("Failed to validate customer: " + e.getMessage());
        }
    }

    public Car addCar(CreateCarReq req) {
    	
    	validateCustomerExists(req.getCustomerId());
        Car car = new Car();
        car.setCustomerId(req.getCustomerId());
        car.setCarName(req.getCarName());
        car.setCarType(req.getCarType());
        car.setCarVariant(req.getCarVariant());
        car.setCarCompany(req.getCarCompany());
        car.setCost(req.getCost());
        return carRepository.save(car);
    }

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    public List<Car> getCarsByCustomerId(Long customerId) {
        return carRepository.findByCustomerId(customerId);
    }
}