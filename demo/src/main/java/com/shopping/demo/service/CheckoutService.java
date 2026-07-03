package com.shopping.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.shopping.demo.cart.Cart;
import com.shopping.demo.cart.CartItem;
import com.shopping.demo.customer.Customer;
import com.shopping.demo.discount.Discount;
import com.shopping.demo.order.Order;
import com.shopping.demo.order.OrderItem;
import com.shopping.demo.store.Store;

@Service
public class CheckoutService {
    public static Order checkout(Customer cus, List<Discount> discounts, Store store){
        Cart cart = cus.getCart();
        if (discounts == null || discounts.isEmpty()) {
            discounts = new ArrayList<>();
        }
        float total = cart.getTotal(discounts);
        List<CartItem> items = cart.getItems();
        List<OrderItem> purchased_items = new ArrayList<>();
        for(CartItem item:items){
            purchased_items.add(new OrderItem(item.getProduct(), item.getAmount()));
        }
        Order order = new Order(purchased_items, total);
        cus.addOrderHistory(order);
        InventoryService.updateInventory(store, order);
        cart.clearItems();
        return order;
    }
}
