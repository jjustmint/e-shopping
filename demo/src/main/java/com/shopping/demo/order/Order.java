package com.shopping.demo.order;

import java.util.List;

public class Order {
    private final float total;
    private List<OrderItem> purchased_items;

    public Order(List<OrderItem> items, float total){
        this.total = total;
        this.purchased_items = items;
    }

    public float getTotal(){
        return total;
    }

    public List<OrderItem> getItems(){
        return purchased_items;
    }
}
