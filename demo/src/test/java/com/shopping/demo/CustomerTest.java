package com.shopping.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.shopping.demo.customer.Customer;
import com.shopping.demo.discount.Discount;
import com.shopping.demo.discount.FixedDiscount;
import com.shopping.demo.discount.PercentageDiscount;
import com.shopping.demo.product.Product;
import com.shopping.demo.store.Store;

public class CustomerTest {
    Customer cus;
    Product laptop;
    Discount fix;
    Discount per;
    Store store;
    @BeforeEach
    void setUp(){
        cus = new Customer("John Doe", "john@gmail.com");
        laptop = new Product("laptop", 1000);
        fix = new FixedDiscount(100);
        per = new PercentageDiscount(10);
        store = new Store();
        store.addProduct(laptop, 10);
    }

}
