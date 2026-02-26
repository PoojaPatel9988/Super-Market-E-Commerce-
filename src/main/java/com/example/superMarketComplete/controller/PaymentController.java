package com.example.superMarketComplete.controller;

import org.springframework.web.bind.annotation.*;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;

import com.stripe.Stripe;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    public PaymentController(@Value("${stripe.api.key}") String stripeKey) {
        Stripe.apiKey = stripeKey;
    }

    @PostMapping("/create-payment-intent")
    public ResponseEntity<Map<String, String>> createPaymentIntent(@RequestBody Map<String, Object> payload) throws Exception {
        Long amount = Long.valueOf(String.valueOf(payload.get("amount")));
        String currency = (String) payload.getOrDefault("currency", "usd");

        PaymentIntentCreateParams params =
                PaymentIntentCreateParams.builder()
                        .setAmount(amount)
                        .setCurrency(currency)
                        .addPaymentMethodType("card")
                        .build();

        PaymentIntent intent = PaymentIntent.create(params);

        Map<String, String> responseData = new HashMap<>();
        responseData.put("clientSecret", intent.getClientSecret());
        return ResponseEntity.ok(responseData);
    }
}
