package com.shopping.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.shopping.demo.discount.FixedDiscount;
import com.shopping.demo.discount.PercentageDiscount;
import com.shopping.demo.product.Product;
import com.shopping.demo.store.Store;

public class StoreTest {
    Store store;
    Product laptop;

    @BeforeEach
    void setUp(){
        store = new Store();
        laptop = new Product("laptop", 1000);
    }

    @Test
    void shouldAddStoreStock(){
        store.addProduct(laptop, 1);
        assertEquals(laptop, store.getStocks().get(0).getProduct());
        assertEquals(1, store.getStocks().get(0).getQuantity());
    }

    @Test
    void shouldSetStockQuantity(){
        store.addProduct(laptop, 1);
        store.setQuantityOfStock(laptop, 2);
        assertEquals(2, store.getStocks().get(0).getQuantity());
    }

    @Test
    void shouldReduceStock(){
        store.addProduct(laptop, 2);
        store.reduceStock(laptop, 1);
        assertEquals(1, store.getStocks().get(0).getQuantity());
    }

    @Test
    void shouldAddFixedDiscount(){
        store.addFixedDiscount(100);
        FixedDiscount discount = (FixedDiscount) store.getDiscounts().get(0);
        assertEquals(100, discount.getAmountOfDiscount());
    }

    @Test
    void shouldAddPercentageDiscount(){
        store.addPercentageDiscount(20);
        PercentageDiscount discount = (PercentageDiscount) store.getDiscounts().get(0);
        assertEquals(20, discount.getAmountOfDiscount());
    }
}
