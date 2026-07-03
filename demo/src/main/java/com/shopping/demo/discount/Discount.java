package com.shopping.demo.discount;

public interface Discount {
    public float apply(float subtotal);
    public String getType();
}
