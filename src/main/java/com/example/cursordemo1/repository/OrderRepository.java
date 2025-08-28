package com.example.cursordemo1.repository;

import com.example.cursordemo1.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    // 根据订单号查找
    Order findByOrderNumber(String orderNumber);
    
    // 根据客户姓名查找
    List<Order> findByCustomerNameContaining(String customerName);
    
    // 根据客户电话查找
    List<Order> findByCustomerPhone(String customerPhone);
    
    // 根据订单类型查找
    List<Order> findByOrderType(String orderType);
    
    // 根据状态查找
    List<Order> findByStatus(String status);
    
    // 根据创建时间范围查找
    List<Order> findByCreateTimeBetween(LocalDateTime startTime, LocalDateTime endTime);
    
    // 根据总金额范围查找
    List<Order> findByTotalAmountBetween(Double minAmount, Double maxAmount);
    
    // 查找指定状态和类型的订单
    List<Order> findByStatusAndOrderType(String status, String orderType);
    
    // 统计指定状态的订单数量
    @Query("SELECT COUNT(o) FROM Order o WHERE o.status = ?1")
    Long countByStatus(String status);
    
    // 统计指定类型的订单数量
    @Query("SELECT COUNT(o) FROM Order o WHERE o.orderType = ?1")
    Long countByOrderType(String orderType);
    
    // 统计指定时间范围内的订单数量
    @Query("SELECT COUNT(o) FROM Order o WHERE o.createTime BETWEEN ?1 AND ?2")
    Long countByCreateTimeBetween(LocalDateTime startTime, LocalDateTime endTime);
    
    // 获取总订单金额
    @Query("SELECT SUM(o.totalAmount) FROM Order o WHERE o.status = '已完成'")
    Double getTotalCompletedAmount();
    
    // 获取今日订单数量
    @Query("SELECT COUNT(o) FROM Order o WHERE DATE(o.createTime) = CURDATE()")
    Long getTodayOrderCount();
    
    // 获取本月订单数量
    @Query("SELECT COUNT(o) FROM Order o WHERE YEAR(o.createTime) = YEAR(CURDATE()) AND MONTH(o.createTime) = MONTH(CURDATE())")
    Long getThisMonthOrderCount();
}






