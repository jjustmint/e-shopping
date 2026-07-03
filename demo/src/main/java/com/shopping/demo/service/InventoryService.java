package com.shopping.demo.service;

import java.util.List;

import com.shopping.demo.order.Order;
import com.shopping.demo.order.OrderItem;
import com.shopping.demo.store.Store;

public class InventoryService {
    public static void updateInventory(Store store, Order order){
        List<OrderItem> items = order.getItems();
        for(OrderItem item: items){
            store.reduceStock(item.getProduct(), item.getAmount());
        }
    }
}
