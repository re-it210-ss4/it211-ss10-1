package com.it211_ss10_01.service;

import com.it211_ss10_01.model.CartItem;
import com.it211_ss10_01.model.CartItemRequest;
import com.it211_ss10_01.repository.CartItemRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class CartItemService {

    @Autowired
    private CartItemRepository cartItemRepository;

    public CartItem addToCart(CartItemRequest request) {
        log.info("Bắt đầu xử lý request thêm sản phẩm vào giỏ hàng: {}", request);

        // Bẫy dữ liệu: Kiểm tra hành vi bất thường của Client
        if (request.getProductId() == null || request.getProductId().trim().isEmpty() || request.getQuantity() <= 0) {
            log.warn("Hành vi bất thường phát hiện: Thêm sản phẩm thất bại do lỗi dữ liệu đầu vào. Request: {}", request);
            throw new IllegalArgumentException("Dữ liệu không hợp lệ");
        }

        // Tìm xem sản phẩm của User đó đã tồn tại chưa
        Optional<CartItem> existingItem = cartItemRepository.findByUserIdAndProductId(request.getUserId(), request.getProductId());

        CartItem savedItem;
        if (existingItem.isPresent()) {
            // Cộng dồn số lượng nếu đã có sẵn
            CartItem item = existingItem.get();
            int newQuantity = item.getQuantity() + request.getQuantity();
            item.setQuantity(newQuantity);
            savedItem = cartItemRepository.save(item);
            log.info("Cập nhật số lượng thành công cho sản phẩm {} của user {}. Số lượng mới: {}",
                    request.getProductId(), request.getUserId(), newQuantity);
        } else {
            // Tạo mới bản ghi nếu chưa tồn tại
            CartItem newItem = CartItem.builder()
                    .userId(request.getUserId())
                    .productId(request.getProductId())
                    .quantity(request.getQuantity())
                    .build();
            savedItem = cartItemRepository.save(newItem);
            log.info("Thêm mới sản phẩm vào giỏ hàng thành công cho user: {}", request.getUserId());
        }

        return savedItem;
    }

    public List<CartItem> getCartByUserId(String userId) {
        log.info("Lấy danh sách giỏ hàng cho userId: {}", userId);
        List<CartItem> items = cartItemRepository.findByUserId(userId);
        log.info("Tìm thấy {} sản phẩm trong giỏ của user: {}", items.size(), userId);
        return items;
    }
}
