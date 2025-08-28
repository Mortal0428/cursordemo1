package com.example.cursordemo1.service;

import com.example.cursordemo1.entity.Car;
import com.example.cursordemo1.repository.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CarService {
    
    private final CarRepository carRepository;
    
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }
    
    public Page<Car> getAllCarsPaged(Pageable pageable) {
        return carRepository.findAll(pageable);
    }
    
    public Optional<Car> getCarById(Long id) {
        return carRepository.findById(id);
    }
    
    public List<Car> getAvailableCars() {
        return carRepository.findAvailableCars();
    }
    
    public List<Car> searchCars(String keyword) {
        return carRepository.findByBrandContainingOrModelContaining(keyword, keyword);
    }
    
    public List<Car> getCarsByStatus(String status) {
        return carRepository.findByStatus(status);
    }
    
    public List<Car> getCarsByPriceRange(Double minPrice, Double maxPrice) {
        return carRepository.findByPriceBetween(minPrice, maxPrice);
    }
    
    @Transactional
    public Car createCar(Car car) {
        return carRepository.save(car);
    }
    
    @Transactional
    public Car updateCar(Long id, Car carDetails) {
        Optional<Car> optionalCar = carRepository.findById(id);
        if (optionalCar.isPresent()) {
            Car car = optionalCar.get();
            car.setBrand(carDetails.getBrand());
            car.setModel(carDetails.getModel());
            car.setYear(carDetails.getYear());
            car.setPrice(carDetails.getPrice());
            car.setStatus(carDetails.getStatus());
            car.setStock(carDetails.getStock());
            car.setDescription(carDetails.getDescription());
            car.setImageUrl(carDetails.getImageUrl());
            return carRepository.save(car);
        }
        throw new RuntimeException("汽车不存在，ID: " + id);
    }
    
    @Transactional
    public void deleteCar(Long id) {
        carRepository.deleteById(id);
    }
    
    @Transactional
    public Car updateStock(Long id, Integer newStock) {
        Optional<Car> optionalCar = carRepository.findById(id);
        if (optionalCar.isPresent()) {
            Car car = optionalCar.get();
            car.setStock(newStock);
            return carRepository.save(car);
        }
        throw new RuntimeException("汽车不存在，ID: " + id);
    }
    
    public Long getAvailableCarCount() {
        return carRepository.countAvailableCars();
    }
    
    public Long getTotalStock() {
        return carRepository.getTotalStock();
    }
}
