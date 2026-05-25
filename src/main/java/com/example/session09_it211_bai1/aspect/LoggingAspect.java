package com.example.session09_it211_bai1.aspect;

import com.example.session09_it211_bai1.model.dto.CartRequestDTO;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {
    @Before("execution(* com.example.session09_it211_bai1.service.CartService.addToCart(..)) && args(dto)")
    public void logBefore(CartRequestDTO dto) {
        log.info("Request tới API AddToCart: User={}, Product={}, Qty={}",
                dto.getUserId(), dto.getProductId(), dto.getQuantity());
    }

    @AfterThrowing(pointcut = "execution(* com.example.session09_it211_bai1.service.*.*(..))", throwing = "ex")
    public void logError(JoinPoint jp, Throwable ex) {
        log.error("Lỗi xảy ra tại {}: {}", jp.getSignature().getName(), ex.getMessage());
    }
}