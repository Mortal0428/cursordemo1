package com.example.cursordemo1.repository;

import com.example.cursordemo1.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    
    List<Car> findByBrandContainingOrModelContaining(String brand, String model);
    
    List<Car> findByStatus(String status);
    
    List<Car> findByPriceBetween(Double minPrice, Double maxPrice);
    
    @Query("SELECT c FROM Car c WHERE c.stock > 0")
    List<Car> findAvailableCars();
    
    @Query("SELECT COUNT(c) FROM Car c WHERE c.status = '在售'")
    Long countAvailableCars();
    
    @Query("SELECT SUM(c.stock) FROM Car c")
    Long getTotalStock();
}






