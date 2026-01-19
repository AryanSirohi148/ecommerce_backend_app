package com.example.ecommerce.service;

import com.example.ecommerce.dto.PaymentWebhookRequest;
import com.example.ecommerce.model.Order;
import com.example.ecommerce.model.Payment;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;
import java.util.UUID;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private RestTemplate restTemplate;

    public Payment createPayment(String orderId, Double amount) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (!"CREATED".equals(order.getStatus())) {
            throw new RuntimeException("Order is not in CREATED state");
        }

        Payment payment = new Payment();
        payment.setOrderId(orderId);
        payment.setAmount(amount);
        payment.setStatus("PENDING");
        payment.setPaymentId("pay_mock_" + UUID.randomUUID().toString());
        payment.setCreatedAt(Instant.now());

        payment = paymentRepository.save(payment);

        // Async trigger for mock webhook
        triggerMockWebhook(payment.getPaymentId(), orderId);

        return payment;
    }

    @Async
    public void triggerMockWebhook(String paymentId, String orderId) {
        try {
            Thread.sleep(3000); // 3 seconds delay

            PaymentWebhookRequest request = new PaymentWebhookRequest();
            request.setEvent("payment.captured");

            PaymentWebhookRequest.Payload payload = new PaymentWebhookRequest.Payload();
            PaymentWebhookRequest.PaymentEntity paymentEntity = new PaymentWebhookRequest.PaymentEntity();
            paymentEntity.setId(paymentId);
            paymentEntity.setOrder_id(orderId);
            paymentEntity.setStatus("captured");

            payload.setPayment(paymentEntity);
            request.setPayload(payload);

            // Call own webhook
            restTemplate.postForEntity("http://localhost:8080/api/webhooks/payment", request, String.class);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void processWebhook(PaymentWebhookRequest request) {
        if ("payment.captured".equals(request.getEvent())) {
            PaymentWebhookRequest.PaymentEntity paymentData = request.getPayload().getPayment();
            String paymentId = paymentData.getId();
            String orderId = paymentData.getOrder_id();
            String status = paymentData.getStatus();

            if ("captured".equals(status)) {
                // Update Payment
                Payment payment = paymentRepository.findByPaymentId(paymentId)
                        .orElseThrow(() -> new RuntimeException("Payment not found"));

                payment.setStatus("SUCCESS");
                paymentRepository.save(payment);

                // Update Order
                Order order = orderRepository.findById(orderId)
                        .orElseThrow(() -> new RuntimeException("Order not found"));
                order.setStatus("PAID");
                orderRepository.save(order);
            }
        }
    }
}
