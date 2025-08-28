package com.example.cursordemo1.controller;

import com.example.cursordemo1.dto.ApiResponse;
import com.example.cursordemo1.entity.Goods;
import com.example.cursordemo1.service.GoodsService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/goods")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class GoodsController {
    
    private final GoodsService goodsService;
    
    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllGoods(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size) {
        try {
            if (page != null && size != null) {
                // 分页查询
                Pageable pageable = PageRequest.of(page, size);
                Page<Goods> goods = goodsService.getAllGoodsPaged(pageable);
                return ResponseEntity.ok(ApiResponse.success("获取货品列表成功", goods));
            } else {
                // 非分页查询
                List<Goods> goods = goodsService.getAllGoods();
                return ResponseEntity.ok(ApiResponse.success("获取货品列表成功", goods));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取货品列表失败: " + e.getMessage()));
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Goods>> getGoodsById(@PathVariable Long id) {
        try {
            return goodsService.getGoodsById(id)
                    .map(goods -> ResponseEntity.ok(ApiResponse.success("获取货品信息成功", goods)))
                    .orElse(ResponseEntity.badRequest().body(ApiResponse.error("货品不存在")));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取货品信息失败: " + e.getMessage()));
        }
    }
    
    @GetMapping("/available")
    public ResponseEntity<ApiResponse<List<Goods>>> getAvailableGoods() {
        try {
            List<Goods> goods = goodsService.getAvailableGoods();
            return ResponseEntity.ok(ApiResponse.success("获取可用货品列表成功", goods));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取可用货品列表失败: " + e.getMessage()));
        }
    }
    
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Goods>>> searchGoods(@RequestParam String keyword) {
        try {
            List<Goods> goods = goodsService.searchGoods(keyword);
            return ResponseEntity.ok(ApiResponse.success("搜索货品成功", goods));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("搜索货品失败: " + e.getMessage()));
        }
    }
    
    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<List<Goods>>> getGoodsByCategory(@PathVariable String category) {
        try {
            List<Goods> goods = goodsService.getGoodsByCategory(category);
            return ResponseEntity.ok(ApiResponse.success("获取分类货品成功", goods));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取分类货品失败: " + e.getMessage()));
        }
    }
    
    @PostMapping
    public ResponseEntity<ApiResponse<Goods>> createGoods(@RequestBody Goods goods) {
        try {
            Goods createdGoods = goodsService.createGoods(goods);
            return ResponseEntity.ok(ApiResponse.success("创建货品成功", createdGoods));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("创建货品失败: " + e.getMessage()));
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Goods>> updateGoods(@PathVariable Long id, @RequestBody Goods goodsDetails) {
        try {
            Goods updatedGoods = goodsService.updateGoods(id, goodsDetails);
            return ResponseEntity.ok(ApiResponse.success("更新货品成功", updatedGoods));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("更新货品失败: " + e.getMessage()));
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteGoods(@PathVariable Long id) {
        try {
            goodsService.deleteGoods(id);
            return ResponseEntity.ok(ApiResponse.success("删除货品成功", "货品已删除"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("删除货品失败: " + e.getMessage()));
        }
    }
    
    @PutMapping("/{id}/stock")
    public ResponseEntity<ApiResponse<Goods>> updateStock(@PathVariable Long id, @RequestParam Integer stock) {
        try {
            Goods updatedGoods = goodsService.updateStock(id, stock);
            return ResponseEntity.ok(ApiResponse.success("更新库存成功", updatedGoods));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("更新库存失败: " + e.getMessage()));
        }
    }
    
    @GetMapping("/stats/count")
    public ResponseEntity<ApiResponse<Long>> getAvailableGoodsCount() {
        try {
            Long count = goodsService.getAvailableGoodsCount();
            return ResponseEntity.ok(ApiResponse.success("获取可用货品数量成功", count));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取可用货品数量失败: " + e.getMessage()));
        }
    }
    
    @GetMapping("/stats/stock")
    public ResponseEntity<ApiResponse<Long>> getTotalStock() {
        try {
            Long stock = goodsService.getTotalStock();
            return ResponseEntity.ok(ApiResponse.success("获取总库存成功", stock));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取总库存失败: " + e.getMessage()));
        }
    }
    
    @GetMapping("/stats/category")
    public ResponseEntity<ApiResponse<List<Object[]>>> getCategoryCount() {
        try {
            List<Object[]> categoryCount = goodsService.getCategoryCount();
            return ResponseEntity.ok(ApiResponse.success("获取分类统计成功", categoryCount));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取分类统计失败: " + e.getMessage()));
        }
    }
}
