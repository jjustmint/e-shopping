package com.shopping.demo.cart;

import com.shopping.demo.product.Product;

public class CartItem {
    private Product product;
    private int amount;

    public CartItem(Product product, int amount){
        this.product = product;
        this.amount = amount;
    }

    public Product getProduct(){
        return product;
    }

    public void addMore(int more){
        amount += more;
    }

    public void decreaseAmount(int num){
        amount -= num;
    }

    public int getAmount(){
        return amount;
    }
}
