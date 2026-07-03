package com.shopping.demo.dto;

public record AddProductRequest(
    String name,
    float price,
    int quantity
) {}
