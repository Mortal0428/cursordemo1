package com.example.cursordemo1.service;

import com.example.cursordemo1.entity.Order;
import com.example.cursordemo1.entity.OrderDetail;
import com.example.cursordemo1.repository.OrderRepository;
import com.example.cursordemo1.repository.OrderDetailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import com.example.cursordemo1.entity.Car;
import com.example.cursordemo1.repository.CarRepository;
import com.example.cursordemo1.entity.Goods;
import com.example.cursordemo1.repository.GoodsRepository;
import com.example.cursordemo1.dto.ShopOrderRequest;

@Service
@RequiredArgsConstructor
public class OrderService {
    
    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final CarRepository carRepository;
    private final GoodsRepository goodsRepository;
    
    // 获取所有订单
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    // 分页获取所有订单
    public Page<Order> getAllOrdersPaged(Pageable pageable) {
        return orderRepository.findAll(pageable);
    }
    
    // 根据ID获取订单
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }
    
    // 根据订单号获取订单
    public Order getOrderByOrderNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber);
    }
    
    // 根据客户姓名搜索订单
    public List<Order> searchOrdersByCustomerName(String customerName) {
        return orderRepository.findByCustomerNameContaining(customerName);
    }
    
    // 根据客户电话搜索订单
    public List<Order> searchOrdersByCustomerPhone(String customerPhone) {
        return orderRepository.findByCustomerPhone(customerPhone);
    }
    
    // 根据订单类型获取订单
    public List<Order> getOrdersByType(String orderType) {
        return orderRepository.findByOrderType(orderType);
    }
    
    // 根据状态获取订单
    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }
    
    // 根据时间范围获取订单
    public List<Order> getOrdersByTimeRange(LocalDateTime startTime, LocalDateTime endTime) {
        return orderRepository.findByCreateTimeBetween(startTime, endTime);
    }
    
    // 根据金额范围获取订单
    public List<Order> getOrdersByAmountRange(Double minAmount, Double maxAmount) {
        return orderRepository.findByTotalAmountBetween(minAmount, maxAmount);
    }
    
    // 创建订单
    @Transactional
    public Order createOrder(Order order) {
        // 生成订单号
        if (order.getOrderNumber() == null || order.getOrderNumber().isEmpty()) {
            order.setOrderNumber(generateOrderNumber());
        }
        
        // 设置默认状态
        if (order.getStatus() == null || order.getStatus().isEmpty()) {
            order.setStatus("处理中");
        }
        
        return orderRepository.save(order);
    }
    
    // 创建商城订单
    @Transactional
    public Order createShopOrder(ShopOrderRequest orderRequest) {
        // 验证请求参数
        if (orderRequest.getCarId() == null && orderRequest.getGoodsId() == null) {
            throw new RuntimeException("必须指定汽车ID或货品ID");
        }
        
        if (orderRequest.getQuantity() == null || orderRequest.getQuantity() <= 0) {
            throw new RuntimeException("购买数量必须大于0");
        }
        
        if (orderRequest.getCustomerName() == null || orderRequest.getCustomerName().trim().isEmpty()) {
            throw new RuntimeException("客户姓名不能为空");
        }
        
        if (orderRequest.getCustomerPhone() == null || orderRequest.getCustomerPhone().trim().isEmpty()) {
            throw new RuntimeException("联系电话不能为空");
        }
        
        // 创建订单
        Order order = new Order();
        order.setCustomerName(orderRequest.getCustomerName());
        order.setCustomerPhone(orderRequest.getCustomerPhone());
        order.setStatus("处理中");
        order.setOrderNumber(generateOrderNumber());
        order.setCreateTime(LocalDateTime.now());
        order.setUpdateTime(LocalDateTime.now());
        
        // 处理汽车订单
        if (orderRequest.getCarId() != null) {
            Car car = carRepository.findById(orderRequest.getCarId())
                    .orElseThrow(() -> new RuntimeException("汽车不存在"));
            
            if (car.getStock() < orderRequest.getQuantity()) {
                throw new RuntimeException("库存不足，当前库存: " + car.getStock() + "台");
            }
            
            order.setOrderType("CAR");
            order.setTotalAmount(car.getPrice().multiply(BigDecimal.valueOf(orderRequest.getQuantity())));
            
            // 更新库存
            car.setStock(car.getStock() - orderRequest.getQuantity());
            carRepository.save(car);
            
            // 保存订单
            Order savedOrder = orderRepository.save(order);
            
            // 创建订单详情
            OrderDetail orderDetail = new OrderDetail();
            orderDetail.setOrderId(savedOrder.getId());
            orderDetail.setProductType(OrderDetail.ProductType.CAR);
            orderDetail.setProductId(car.getId());
            orderDetail.setQuantity(orderRequest.getQuantity());
            orderDetail.setUnitPrice(car.getPrice());
            orderDetail.setTotalPrice(order.getTotalAmount());
            orderDetail.setCreatedAt(LocalDateTime.now());
            orderDetail.setUpdatedAt(LocalDateTime.now());
            orderDetailRepository.save(orderDetail);
            
            return savedOrder;
        }
        
        // 处理货品订单
        if (orderRequest.getGoodsId() != null) {
            Goods goods = goodsRepository.findById(orderRequest.getGoodsId())
                    .orElseThrow(() -> new RuntimeException("货品不存在"));
            
            if (goods.getStock() < orderRequest.getQuantity()) {
                throw new RuntimeException("库存不足，当前库存: " + goods.getStock() + "件");
            }
            
            order.setOrderType("GOODS");
            order.setTotalAmount(goods.getPrice().multiply(BigDecimal.valueOf(orderRequest.getQuantity())));
            
            // 更新库存
            goods.setStock(goods.getStock() - orderRequest.getQuantity());
            goodsRepository.save(goods);
            
            // 保存订单
            Order savedOrder = orderRepository.save(order);
            
            // 创建订单详情
            OrderDetail orderDetail = new OrderDetail();
            orderDetail.setOrderId(savedOrder.getId());
            orderDetail.setProductType(OrderDetail.ProductType.GOODS);
            orderDetail.setProductId(goods.getId());
            orderDetail.setQuantity(orderRequest.getQuantity());
            orderDetail.setUnitPrice(goods.getPrice());
            orderDetail.setTotalPrice(order.getTotalAmount());
            orderDetail.setCreatedAt(LocalDateTime.now());
            orderDetail.setUpdatedAt(LocalDateTime.now());
            orderDetailRepository.save(orderDetail);
            
            return savedOrder;
        }
        
        throw new RuntimeException("订单创建失败");
    }
    
    // 更新订单
    @Transactional
    public Order updateOrder(Long id, Order orderDetails) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("订单不存在"));
        
        // 更新订单信息
        if (orderDetails.getCustomerName() != null) {
            order.setCustomerName(orderDetails.getCustomerName());
        }
        if (orderDetails.getCustomerPhone() != null) {
            order.setCustomerPhone(orderDetails.getCustomerPhone());
        }
        if (orderDetails.getOrderType() != null) {
            order.setOrderType(orderDetails.getOrderType());
        }
        if (orderDetails.getTotalAmount() != null) {
            order.setTotalAmount(orderDetails.getTotalAmount());
        }
        if (orderDetails.getStatus() != null) {
            order.setStatus(orderDetails.getStatus());
        }
        
        return orderRepository.save(order);
    }
    
    // 删除订单
    @Transactional
    public void deleteOrder(Long id) {
        // 先删除订单详情
        List<OrderDetail> details = orderDetailRepository.findByOrderId(id);
        orderDetailRepository.deleteAll(details);
        
        // 再删除订单
        orderRepository.deleteById(id);
    }
    
    // 更新订单状态
    @Transactional
    public Order updateOrderStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("订单不存在"));
        
        order.setStatus(status);
        return orderRepository.save(order);
    }
    
    // 获取订单详情
    public List<OrderDetail> getOrderDetails(Long orderId) {
        return orderDetailRepository.findByOrderId(orderId);
    }
    
    // 添加订单详情
    @Transactional
    public OrderDetail addOrderDetail(OrderDetail orderDetail) {
        // 计算总价
        if (orderDetail.getUnitPrice() != null && orderDetail.getQuantity() != null) {
            BigDecimal totalPrice = orderDetail.getUnitPrice().multiply(BigDecimal.valueOf(orderDetail.getQuantity()));
            orderDetail.setTotalPrice(totalPrice);
        }
        
        return orderDetailRepository.save(orderDetail);
    }
    
    // 删除订单详情
    @Transactional
    public void deleteOrderDetail(Long detailId) {
        orderDetailRepository.deleteById(detailId);
    }
    
    // 获取订单统计信息
    public Long getOrderCountByStatus(String status) {
        return orderRepository.countByStatus(status);
    }
    
    public Long getOrderCountByType(String orderType) {
        return orderRepository.countByOrderType(orderType);
    }
    
    public Long getTodayOrderCount() {
        return orderRepository.getTodayOrderCount();
    }
    
    public Long getThisMonthOrderCount() {
        return orderRepository.getThisMonthOrderCount();
    }
    
    public Double getTotalCompletedAmount() {
        return orderRepository.getTotalCompletedAmount();
    }
    
    // 生成订单号
    private String generateOrderNumber() {
        return "ORD" + System.currentTimeMillis();
    }
}
