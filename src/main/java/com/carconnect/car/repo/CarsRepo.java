package com.carconnect.car.repo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.carconnect.car.entity.Car;

public interface CarsRepo extends JpaRepository<Car, Long> {
    List<Car> findByCustomerId(Long customerId);
}
