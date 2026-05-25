package com.example.session09_it211_bai1.service;

import com.example.session09_it211_bai1.model.dto.CartRequestDTO;
import com.example.session09_it211_bai1.model.entity.CartItem;
import com.example.session09_it211_bai1.repository.CartItemRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartItemRepository repository;

    @Transactional
    public void addToCart(CartRequestDTO dto) {
        Optional<CartItem> existing = repository.findByUserIdAndProductId(dto.getUserId(), dto.getProductId());
        if (existing.isPresent()) {
            CartItem item = existing.get();
            item.setQuantity(item.getQuantity() + dto.getQuantity());
            repository.save(item);
        } else {
            CartItem newItem = new CartItem();
            newItem.setUserId(dto.getUserId());
            newItem.setProductId(dto.getProductId());
            newItem.setQuantity(dto.getQuantity());
            repository.save(newItem);
        }
    }

    public List<CartItem> getCartByUserId(String userId) {
        // Truy vấn dữ liệu từ DB
        List<CartItem> items = repository.findByUserId(userId);

        // Kiểm tra nếu không có sản phẩm nào
        if (items.isEmpty()) {
            // Bạn có thể chọn trả về danh sách rỗng hoặc throw một Exception
            return Collections.emptyList();
        }

        return items;
    }
}