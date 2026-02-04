package com.manhduc205.ezgear.services;

import com.manhduc205.ezgear.dtos.request.order.CreateOrderRequest;

import com.manhduc205.ezgear.dtos.responses.order.OrderListResponse;
import com.manhduc205.ezgear.dtos.responses.order.OrderPlacementResponse;
import com.manhduc205.ezgear.dtos.responses.order.OrderResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderService {
    OrderPlacementResponse createOrder(CreateOrderRequest req, Long userId, String paymentMethod, HttpServletRequest httpRequest);
    OrderResponse getOrderDetail(Long userId, String orderCode);
    List<OrderListResponse> getMyOrders(Long userId);
    List<OrderResponse> getOrdersForPicking(Long userId);
    void cancelOrder(String orderCode, Long userId);
    void updateOrderStatus(String orderCode, String status, Long userId);

    Page<OrderListResponse> getAllOrdersForAdmin(Long userId, String status, Long branchId, String keyword, LocalDateTime startDate, LocalDateTime endDate, Pageable pageable);

    void confirmPayment(String orderCode, Long adminId);
}
