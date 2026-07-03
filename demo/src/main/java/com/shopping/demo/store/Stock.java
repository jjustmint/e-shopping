package com.shopping.demo.store;

import com.shopping.demo.product.Product;

public class Stock {
    private Product product;
    private int quantity;

    public Stock(Product product, int quantity){
        this.product = product;
        this.quantity = quantity;
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
    
    public Product getProduct(){
        return product;
    }

    public int getQuantity(){
        return quantity;
    }
}
