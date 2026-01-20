package com.ticket.booking.api.gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;


@RestController
@RequestMapping("/fallback")
public class FallbackController {
    
    @GetMapping("/booking")
    public Mono<String> bookingFallback() {
        return Mono.just("booking service is down, please try again later.");
    }

    @GetMapping("/inventory")
    public Mono<String> inventoryFallback() {
        return Mono.just("inventory service is down, please try again later.");
    }

    @GetMapping("/payment")
    public Mono<String> paymentFallback() {
        return Mono.just("payment service is down, please try again later.");
    }
    
    @GetMapping("/notification")
    public Mono<String> notificationFallback() {
        return Mono.just("notification service is down, please try again later.");
    }
   
    @GetMapping("/auth")
    public Mono<String> authFallback() {
        return Mono.just("authentication service is down, please try again later.");
    }
    

}