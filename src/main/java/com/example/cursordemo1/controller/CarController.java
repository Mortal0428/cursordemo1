package com.example.cursordemo1.controller;

import com.example.cursordemo1.dto.ApiResponse;
import com.example.cursordemo1.entity.Car;
import com.example.cursordemo1.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CarController {
    
    private final CarService carService;
    
    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllCars(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size) {
        try {
            if (page != null && size != null) {
                // 分页查询
                Pageable pageable = PageRequest.of(page, size);
                Page<Car> cars = carService.getAllCarsPaged(pageable);
                return ResponseEntity.ok(ApiResponse.success("获取汽车列表成功", cars));
            } else {
                // 非分页查询
                List<Car> cars = carService.getAllCars();
                return ResponseEntity.ok(ApiResponse.success("获取汽车列表成功", cars));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取汽车列表失败: " + e.getMessage()));
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Car>> getCarById(@PathVariable Long id) {
        try {
            return carService.getCarById(id)
                    .map(car -> ResponseEntity.ok(ApiResponse.success("获取汽车信息成功", car)))
                    .orElse(ResponseEntity.badRequest().body(ApiResponse.error("汽车不存在")));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取汽车信息失败: " + e.getMessage()));
        }
    }
    
    @GetMapping("/available")
    public ResponseEntity<ApiResponse<List<Car>>> getAvailableCars() {
        try {
            List<Car> cars = carService.getAvailableCars();
            return ResponseEntity.ok(ApiResponse.success("获取可用汽车列表成功", cars));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取可用汽车列表失败: " + e.getMessage()));
        }
    }
    
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Car>>> searchCars(@RequestParam String keyword) {
        try {
            List<Car> cars = carService.searchCars(keyword);
            return ResponseEntity.ok(ApiResponse.success("搜索汽车成功", cars));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("搜索汽车失败: " + e.getMessage()));
        }
    }
    
    @PostMapping
    public ResponseEntity<ApiResponse<Car>> createCar(@RequestBody Car car) {
        try {
            Car createdCar = carService.createCar(car);
            return ResponseEntity.ok(ApiResponse.success("创建汽车成功", createdCar));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("创建汽车失败: " + e.getMessage()));
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Car>> updateCar(@PathVariable Long id, @RequestBody Car carDetails) {
        try {
            Car updatedCar = carService.updateCar(id, carDetails);
            return ResponseEntity.ok(ApiResponse.success("更新汽车成功", updatedCar));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("更新汽车失败: " + e.getMessage()));
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteCar(@PathVariable Long id) {
        try {
            carService.deleteCar(id);
            return ResponseEntity.ok(ApiResponse.success("删除汽车成功", "汽车已删除"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("删除汽车失败: " + e.getMessage()));
        }
    }
    
    @PutMapping("/{id}/stock")
    public ResponseEntity<ApiResponse<Car>> updateStock(@PathVariable Long id, @RequestParam Integer stock) {
        try {
            Car updatedCar = carService.updateStock(id, stock);
            return ResponseEntity.ok(ApiResponse.success("更新库存成功", updatedCar));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("更新库存失败: " + e.getMessage()));
        }
    }
    
    @GetMapping("/stats/count")
    public ResponseEntity<ApiResponse<Long>> getAvailableCarCount() {
        try {
            Long count = carService.getAvailableCarCount();
            return ResponseEntity.ok(ApiResponse.success("获取可用汽车数量成功", count));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取可用汽车数量失败: " + e.getMessage()));
        }
    }
    
    @GetMapping("/stats/stock")
    public ResponseEntity<ApiResponse<Long>> getTotalStock() {
        try {
            Long stock = carService.getTotalStock();
            return ResponseEntity.ok(ApiResponse.success("获取总库存成功", stock));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取总库存失败: " + e.getMessage()));
        }
    }
}
