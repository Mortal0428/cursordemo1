package com.example.cursordemo1.service;

import com.example.cursordemo1.entity.Goods;
import com.example.cursordemo1.repository.GoodsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GoodsService {
    
    private final GoodsRepository goodsRepository;
    
    public List<Goods> getAllGoods() {
        return goodsRepository.findAll();
    }
    
    public Page<Goods> getAllGoodsPaged(Pageable pageable) {
        return goodsRepository.findAll(pageable);
    }
    
    public Optional<Goods> getGoodsById(Long id) {
        return goodsRepository.findById(id);
    }
    
    public List<Goods> getAvailableGoods() {
        return goodsRepository.findAvailableGoods();
    }
    
    public List<Goods> searchGoods(String keyword) {
        return goodsRepository.findByNameContaining(keyword);
    }
    
    public List<Goods> getGoodsByCategory(String category) {
        return goodsRepository.findByCategory(category);
    }
    
    public List<Goods> getGoodsBySupplier(String supplier) {
        return goodsRepository.findBySupplier(supplier);
    }
    
    public List<Goods> getGoodsByPriceRange(Double minPrice, Double maxPrice) {
        return goodsRepository.findByPriceBetween(minPrice, maxPrice);
    }
    
    @Transactional
    public Goods createGoods(Goods goods) {
        return goodsRepository.save(goods);
    }
    
    @Transactional
    public Goods updateGoods(Long id, Goods goodsDetails) {
        Optional<Goods> optionalGoods = goodsRepository.findById(id);
        if (optionalGoods.isPresent()) {
            Goods goods = optionalGoods.get();
            goods.setName(goodsDetails.getName());
            goods.setCategory(goodsDetails.getCategory());
            goods.setPrice(goodsDetails.getPrice());
            goods.setStock(goodsDetails.getStock());
            goods.setSupplier(goodsDetails.getSupplier());
            goods.setDescription(goodsDetails.getDescription());
            goods.setImageUrl(goodsDetails.getImageUrl());
            return goodsRepository.save(goods);
        }
        throw new RuntimeException("货品不存在，ID: " + id);
    }
    
    @Transactional
    public void deleteGoods(Long id) {
        goodsRepository.deleteById(id);
    }
    
    @Transactional
    public Goods updateStock(Long id, Integer newStock) {
        Optional<Goods> optionalGoods = goodsRepository.findById(id);
        if (optionalGoods.isPresent()) {
            Goods goods = optionalGoods.get();
            goods.setStock(newStock);
            return goodsRepository.save(goods);
        }
        throw new RuntimeException("货品不存在，ID: " + id);
    }
    
    public Long getAvailableGoodsCount() {
        return goodsRepository.countAvailableGoods();
    }
    
    public Long getTotalStock() {
        return goodsRepository.getTotalStock();
    }
    
    public List<Object[]> getCategoryCount() {
        return goodsRepository.getCategoryCount();
    }
}
