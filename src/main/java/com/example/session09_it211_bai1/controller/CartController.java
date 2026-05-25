package com.example.session09_it211_bai1.controller;

import com.example.session09_it211_bai1.model.dto.CartRequestDTO;
import com.example.session09_it211_bai1.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService service;

    @PostMapping("/add")
    public ResponseEntity<String> add(@Valid @RequestBody CartRequestDTO dto) {
        service.addToCart(dto);
        return ResponseEntity.ok("Thêm thành công");
    }
    @GetMapping("/{userId}")
    public ResponseEntity<?> getCartItems(@PathVariable String userId) {
        return ResponseEntity.ok(service.getCartByUserId(userId));
    }
}