package com.manhduc205.ezgear.controllers;

import com.manhduc205.ezgear.dtos.request.ProductPaymentRequest;

import com.manhduc205.ezgear.dtos.responses.VNPayResponse;
import com.manhduc205.ezgear.services.PaymentService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @Value("${vnpay.frontend-url}")
    private String frontendUrl;

    @Value("${vnpay.frontend-path}")
    private String frontendPath;

    @PostMapping("/cod")
    public ResponseEntity<String> createCodPayment(@RequestBody ProductPaymentRequest req) {
        paymentService.createCodPayment(req);
        return ResponseEntity.ok("COD payment created successfully");
    }

    @PostMapping("/vnpay/create")
    public ResponseEntity<VNPayResponse> createPaymentVNPay(@RequestBody ProductPaymentRequest req) {
        return ResponseEntity.ok(paymentService.createPaymentVNPay(req));
    }

    @GetMapping("/vnpay/return")
    public void VNPayResult(HttpServletRequest request, HttpServletResponse response) throws IOException {
        paymentService.handleVnPayCallback(request);

        String vnpResponseCode = request.getParameter("vnp_ResponseCode");
        String orderCode = request.getParameter("vnp_TxnRef");

        // https://ezgear.duckdns.org/modules/checkout/checkout.html?vnp_ResponseCode=00&code=VNP123
        String redirectUrl = String.format("%s%s?vnp_ResponseCode=%s&code=%s",
                frontendUrl, frontendPath, vnpResponseCode, orderCode);

        response.sendRedirect(redirectUrl);
    }
}
