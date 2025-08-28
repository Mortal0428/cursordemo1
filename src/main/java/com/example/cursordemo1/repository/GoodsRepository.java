package com.example.cursordemo1.repository;

import com.example.cursordemo1.entity.Goods;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GoodsRepository extends JpaRepository<Goods, Long> {
    
    List<Goods> findByNameContaining(String name);
    
    List<Goods> findByCategory(String category);
    
    List<Goods> findBySupplier(String supplier);
    
    List<Goods> findByPriceBetween(Double minPrice, Double maxPrice);
    
    @Query("SELECT g FROM Goods g WHERE g.stock > 0")
    List<Goods> findAvailableGoods();
    
    @Query("SELECT COUNT(g) FROM Goods g WHERE g.stock > 0")
    Long countAvailableGoods();
    
    @Query("SELECT SUM(g.stock) FROM Goods g")
    Long getTotalStock();
    
    @Query("SELECT g.category, COUNT(g) FROM Goods g GROUP BY g.category")
    List<Object[]> getCategoryCount();
}






