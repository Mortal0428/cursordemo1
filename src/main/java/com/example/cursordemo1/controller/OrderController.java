package com.example.cursordemo1.controller;

import com.example.cursordemo1.dto.ApiResponse;
import com.example.cursordemo1.dto.ShopOrderRequest;
import com.example.cursordemo1.entity.Order;
import com.example.cursordemo1.entity.OrderDetail;
import com.example.cursordemo1.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrderController {
    
    private final OrderService orderService;
    
    // 获取所有订单
    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllOrders(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size) {
        try {
            if (page != null && size != null) {
                // 分页查询
                Pageable pageable = PageRequest.of(page, size);
                Page<Order> orders = orderService.getAllOrdersPaged(pageable);
                return ResponseEntity.ok(ApiResponse.success(orders));
            } else {
                // 非分页查询
                List<Order> orders = orderService.getAllOrders();
                return ResponseEntity.ok(ApiResponse.success(orders));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取订单列表失败: " + e.getMessage()));
        }
    }
    
    // 根据ID获取订单
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Order>> getOrderById(@PathVariable Long id) {
        try {
            return orderService.getOrderById(id)
                    .map(order -> ResponseEntity.ok(ApiResponse.success(order)))
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取订单失败: " + e.getMessage()));
        }
    }
    
    // 根据订单号获取订单
    @GetMapping("/number/{orderNumber}")
    public ResponseEntity<ApiResponse<Order>> getOrderByOrderNumber(@PathVariable String orderNumber) {
        try {
            Order order = orderService.getOrderByOrderNumber(orderNumber);
            if (order != null) {
                return ResponseEntity.ok(ApiResponse.success(order));
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取订单失败: " + e.getMessage()));
        }
    }
    
    // 搜索订单
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Order>>> searchOrders(
            @RequestParam(required = false) String customerName,
            @RequestParam(required = false) String customerPhone,
            @RequestParam(required = false) String orderType,
            @RequestParam(required = false) String status) {
        try {
            List<Order> orders = null;
            
            if (customerName != null && !customerName.isEmpty()) {
                orders = orderService.searchOrdersByCustomerName(customerName);
            } else if (customerPhone != null && !customerPhone.isEmpty()) {
                orders = orderService.searchOrdersByCustomerPhone(customerPhone);
            } else if (orderType != null && !orderType.isEmpty()) {
                orders = orderService.getOrdersByType(orderType);
            } else if (status != null && !status.isEmpty()) {
                orders = orderService.getOrdersByStatus(status);
            } else {
                orders = orderService.getAllOrders();
            }
            
            return ResponseEntity.ok(ApiResponse.success(orders));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("搜索订单失败: " + e.getMessage()));
        }
    }
    
    // 根据时间范围获取订单
    @GetMapping("/time-range")
    public ResponseEntity<ApiResponse<List<Order>>> getOrdersByTimeRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {
        try {
            List<Order> orders = orderService.getOrdersByTimeRange(startTime, endTime);
            return ResponseEntity.ok(ApiResponse.success(orders));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取订单失败: " + e.getMessage()));
        }
    }
    
    // 根据金额范围获取订单
    @GetMapping("/amount-range")
    public ResponseEntity<ApiResponse<List<Order>>> getOrdersByAmountRange(
            @RequestParam Double minAmount,
            @RequestParam Double maxAmount) {
        try {
            List<Order> orders = orderService.getOrdersByAmountRange(minAmount, maxAmount);
            return ResponseEntity.ok(ApiResponse.success(orders));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取订单失败: " + e.getMessage()));
        }
    }
    
    // 创建订单
    @PostMapping
    public ResponseEntity<ApiResponse<Order>> createOrder(@RequestBody Order order) {
        try {
            Order createdOrder = orderService.createOrder(order);
            return ResponseEntity.ok(ApiResponse.success(createdOrder));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("创建订单失败: " + e.getMessage()));
        }
    }
    
    // 商城下单API
    @PostMapping("/shop")
    public ResponseEntity<ApiResponse<Order>> createShopOrder(@RequestBody ShopOrderRequest orderRequest) {
        try {
            Order order = orderService.createShopOrder(orderRequest);
            return ResponseEntity.ok(ApiResponse.success("下单成功", order));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("下单失败: " + e.getMessage()));
        }
    }
    
    // 更新订单
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Order>> updateOrder(@PathVariable Long id, @RequestBody Order orderDetails) {
        try {
            Order updatedOrder = orderService.updateOrder(id, orderDetails);
            return ResponseEntity.ok(ApiResponse.success(updatedOrder));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("更新订单失败: " + e.getMessage()));
        }
    }
    
    // 删除订单
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteOrder(@PathVariable Long id) {
        try {
            orderService.deleteOrder(id);
            return ResponseEntity.ok(ApiResponse.success("订单删除成功"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("删除订单失败: " + e.getMessage()));
        }
    }
    
    // 更新订单状态
    @PutMapping("/{id}/status")
    public ResponseEntity<ApiResponse<Order>> updateOrderStatus(
            @PathVariable Long id, 
            @RequestParam String status) {
        try {
            Order updatedOrder = orderService.updateOrderStatus(id, status);
            return ResponseEntity.ok(ApiResponse.success(updatedOrder));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("更新订单状态失败: " + e.getMessage()));
        }
    }
    
    // 获取订单详情
    @GetMapping("/{id}/details")
    public ResponseEntity<ApiResponse<List<OrderDetail>>> getOrderDetails(@PathVariable Long id) {
        try {
            List<OrderDetail> details = orderService.getOrderDetails(id);
            return ResponseEntity.ok(ApiResponse.success(details));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取订单详情失败: " + e.getMessage()));
        }
    }
    
    // 添加订单详情
    @PostMapping("/{id}/details")
    public ResponseEntity<ApiResponse<OrderDetail>> addOrderDetail(
            @PathVariable Long id, 
            @RequestBody OrderDetail orderDetail) {
        try {
            orderDetail.setOrderId(id);
            OrderDetail createdDetail = orderService.addOrderDetail(orderDetail);
            return ResponseEntity.ok(ApiResponse.success(createdDetail));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("添加订单详情失败: " + e.getMessage()));
        }
    }
    
    // 删除订单详情
    @DeleteMapping("/details/{detailId}")
    public ResponseEntity<ApiResponse<String>> deleteOrderDetail(@PathVariable Long detailId) {
        try {
            orderService.deleteOrderDetail(detailId);
            return ResponseEntity.ok(ApiResponse.success("订单详情删除成功"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("删除订单详情失败: " + e.getMessage()));
        }
    }
    
    // 获取订单统计信息
    @GetMapping("/stats/count-by-status")
    public ResponseEntity<ApiResponse<Long>> getOrderCountByStatus(@RequestParam String status) {
        try {
            Long count = orderService.getOrderCountByStatus(status);
            return ResponseEntity.ok(ApiResponse.success(count));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取统计信息失败: " + e.getMessage()));
        }
    }
    
    @GetMapping("/stats/count-by-type")
    public ResponseEntity<ApiResponse<Long>> getOrderCountByType(@RequestParam String orderType) {
        try {
            Long count = orderService.getOrderCountByType(orderType);
            return ResponseEntity.ok(ApiResponse.success(count));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取统计信息失败: " + e.getMessage()));
        }
    }
    
    @GetMapping("/stats/today-count")
    public ResponseEntity<ApiResponse<Long>> getTodayOrderCount() {
        try {
            Long count = orderService.getTodayOrderCount();
            return ResponseEntity.ok(ApiResponse.success(count));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取统计信息失败: " + e.getMessage()));
        }
    }
    
    @GetMapping("/stats/month-count")
    public ResponseEntity<ApiResponse<Long>> getThisMonthOrderCount() {
        try {
            Long count = orderService.getThisMonthOrderCount();
            return ResponseEntity.ok(ApiResponse.success(count));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取统计信息失败: " + e.getMessage()));
        }
    }
    
    @GetMapping("/stats/total-amount")
    public ResponseEntity<ApiResponse<Double>> getTotalCompletedAmount() {
        try {
            Double amount = orderService.getTotalCompletedAmount();
            return ResponseEntity.ok(ApiResponse.success(amount));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("获取统计信息失败: " + e.getMessage()));
        }
    }

}
