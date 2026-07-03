package com.shopping.demo.dto;

import java.util.List;

import com.shopping.demo.cart.CartItem;

public record CartResponse(
    List<CartItem> items,
    float subtotal
) {}
