package com.shopping.demo.customer;

import java.util.ArrayList;
import java.util.List;

import com.shopping.demo.cart.Cart;
import com.shopping.demo.discount.Discount;
import com.shopping.demo.order.Order;

public class Customer {
    private String name;
    private String email;
    private List<Order> order_history;
    private List<Discount> discounts;
    private Cart cart;

    public Customer(String name, String email){
        this.name = name;
        this.email = email;
        order_history = new ArrayList<>();
        discounts = new ArrayList<>();
        cart = new Cart();
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public List<Order> getOrderHistory(){
        return order_history;
    }

    public List<Discount> getDiscounts(){
        return discounts;
    }

    public Cart getCart(){
        return cart;
    }

    public void redeemDiscount(Discount discount){
        discounts.add(discount);
    }

    public void addOrderHistory(Order order){
        order_history.add(order);
    }
}
