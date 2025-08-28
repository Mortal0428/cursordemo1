package com.example.cursordemo1.repository;

import com.example.cursordemo1.entity.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {
    
    // 根据订单ID查找所有详情
    List<OrderDetail> findByOrderId(Long orderId);
    
    // 根据产品类型查找
    List<OrderDetail> findByProductType(OrderDetail.ProductType productType);
    
    // 根据产品ID查找
    List<OrderDetail> findByProductId(Long productId);
    
    // 根据产品类型和产品ID查找
    List<OrderDetail> findByProductTypeAndProductId(OrderDetail.ProductType productType, Long productId);
    
    // 统计指定订单的产品数量
    @Query("SELECT COUNT(od) FROM OrderDetail od WHERE od.orderId = ?1")
    Long countByOrderId(Long orderId);
    
    // 获取指定订单的总金额
    @Query("SELECT SUM(od.totalPrice) FROM OrderDetail od WHERE od.orderId = ?1")
    Double getTotalAmountByOrderId(Long orderId);
    
    // 获取指定产品的销售统计
    @Query("SELECT SUM(od.quantity), SUM(od.totalPrice) FROM OrderDetail od WHERE od.productType = ?1 AND od.productId = ?2")
    Object[] getProductSalesStats(OrderDetail.ProductType productType, Long productId);
}






