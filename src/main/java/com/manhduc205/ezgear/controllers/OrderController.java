package com.manhduc205.ezgear.controllers;

import com.manhduc205.ezgear.dtos.request.order.CreateOrderRequest;
import com.manhduc205.ezgear.dtos.responses.ApiResponse;
import com.manhduc205.ezgear.dtos.responses.order.OrderListResponse;
import com.manhduc205.ezgear.dtos.responses.order.OrderPlacementResponse;
import com.manhduc205.ezgear.dtos.responses.order.OrderResponse;
import com.manhduc205.ezgear.security.CustomUserDetails;
import com.manhduc205.ezgear.services.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/place")
    public ResponseEntity<OrderPlacementResponse> placeOrder(@RequestBody @Valid CreateOrderRequest req, @AuthenticationPrincipal CustomUserDetails user, HttpServletRequest httpServletRequest) {
        Long userId = user.getId();
        OrderPlacementResponse response = orderService.createOrder(
                req,
                userId,
                req.getPaymentMethod(),
                httpServletRequest
        );

        return ResponseEntity.ok(response);
    }
    @GetMapping("/{orderCode}")
    public ResponseEntity<OrderResponse> getOrderDetail(@PathVariable String orderCode, @AuthenticationPrincipal CustomUserDetails user) {
        return ResponseEntity.ok(orderService.getOrderDetail(user.getId(), orderCode));
    }
    @GetMapping("/my-orders")
    public ResponseEntity<List<OrderListResponse>> getMyOrders(@AuthenticationPrincipal CustomUserDetails user) {
        return ResponseEntity.ok(orderService.getMyOrders(user.getId()));
    }
    @PostMapping("/cancel/{orderCode}")
    public ResponseEntity<String> cancelOrder(@PathVariable String orderCode, @AuthenticationPrincipal CustomUserDetails user) {
        orderService.cancelOrder(orderCode, user.getId());
        return ResponseEntity.ok("Order cancelled successfully");
    }

    @GetMapping("/manage/all")
    public ResponseEntity<ApiResponse> getAllOrders(
            @AuthenticationPrincipal CustomUserDetails user,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long branchId,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {

        Pageable pageable = PageRequest.of(page, limit, Sort.by("createdAt").descending());

        Page<OrderListResponse> orders = orderService.getAllOrdersForAdmin(
                user.getId(), status, branchId, keyword, startDate, endDate, pageable
        );

        return ResponseEntity.ok(ApiResponse.builder()
                .success(true)
                .message("Lấy danh sách đơn hàng thành công")
                .payload(orders)
                .build());
    }
    @PostMapping("/{orderCode}/confirm-payment")
    public ResponseEntity<ApiResponse> confirmPayment(
            @PathVariable String orderCode,
            @AuthenticationPrincipal CustomUserDetails user
    ) {
        orderService.confirmPayment(orderCode, user.getId());

        return ResponseEntity.ok(ApiResponse.builder()
                .success(true)
                .message("Đã xác nhận thanh toán & Tạo hóa đơn thành công")
                .build());
    }

    @PostMapping("/update-status/{orderCode}")
    public ResponseEntity<?> updateOrderStatus(
            @PathVariable String orderCode,
            @RequestParam String status,
            @AuthenticationPrincipal CustomUserDetails user
    ) {
        orderService.updateOrderStatus(orderCode, status, user.getId());
        return ResponseEntity.ok("Order status updated successfully");
    }

    @GetMapping("manage/picking")
    public ResponseEntity<?> getOrdersForPicking(@AuthenticationPrincipal CustomUserDetails user) {
        List<OrderResponse> orders = orderService.getOrdersForPicking(user.getId());
        return ResponseEntity.ok(orders);
    }
}