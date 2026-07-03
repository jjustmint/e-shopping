package com.shopping.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.shopping.demo.customer.Customer;
import com.shopping.demo.discount.Discount;
import com.shopping.demo.discount.FixedDiscount;
import com.shopping.demo.product.Product;
import com.shopping.demo.service.CheckoutService;
import com.shopping.demo.store.Store;
import com.shopping.demo.order.Order;

public class OrderTest {
    private Product phone;
    private Store store;
    private Customer cus;

    @BeforeEach
    void setUp(){
        cus = new Customer("John Doe", "john@gmail.com");
        phone = new Product("Phone", 1000);
        store = new Store();
        store.addProduct(phone, 10);
    }

    @Test
    void shouldCreateOrderFromCart(){
        cus.getCart().addProduct(phone, 1);
        List<Discount> discounts = List.of(new FixedDiscount(100));
        Order order = CheckoutService.checkout(cus, discounts, store);
        assertEquals(900, order.getTotal());
    }

    @Test
    void shouldClearCartItemsAfterCheckout(){
        cus.getCart().addProduct(phone, 1);
        List<Discount> discounts = List.of(new FixedDiscount(100));
        Order order = CheckoutService.checkout(cus, discounts, store);
        assertEquals(0, cus.getCart().getItems().size());
    }
}
