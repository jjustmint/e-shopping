package com.shopping.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import java.util.Arrays;

import org.junit.jupiter.api.*;

import com.shopping.demo.cart.Cart;
import com.shopping.demo.discount.Discount;
import com.shopping.demo.discount.FixedDiscount;
import com.shopping.demo.discount.PercentageDiscount;
import com.shopping.demo.product.Product;

public class CartTest {
    private Product laptop;
    private Cart cart;

    @BeforeEach
    void setUp(){
        laptop = new Product(
            "Laptop",
            1000
        );
        cart = new Cart();
    }

    @Test
    void shouldHaveNoItemsWhenCartIsCreated(){
        assertEquals(0, cart.getItems().size());
    }

    @Test
    void shouldAddProductToCart(){
        cart.addProduct(laptop, 1);
        assertEquals(1, cart.getItems().size());
    }

    @Test
    void shouldAddProductZeroAmountToCart(){
        assertThrows(IllegalArgumentException.class, 
            () -> cart.addProduct(laptop, 0));
    }

    @Test
    void shouldAddSameProductToCart(){
        cart.addProduct(laptop, 1);
        cart.addProduct(laptop, 1);
        assertEquals(1, cart.getItems().size());
        assertEquals(laptop, cart.getItems().getFirst().getProduct());
        assertEquals(2, cart.getItems().getFirst().getAmount());
    }

    @Test
    void shouldReturnZeroWhenCartIsEmpty(){
        assertEquals(0, cart.getSubTotal());
    }

    @Test
    void shouldCalculateSubTotalPrice(){
        cart.addProduct(laptop, 2);
        assertEquals(2000, cart.getSubTotal());
    }

    @Test
    void shouldApplyTenPercentDiscount(){
        Discount discount = new PercentageDiscount(10);
        List<Discount> discounts = Arrays.asList(discount);
        cart.addProduct(laptop, 1);
        assertEquals(900, cart.getTotal(discounts));
    }

    @Test
    void shouldApplyFixedDiscount(){
        List<Discount> discounts = List.of(new FixedDiscount(100));
        cart.addProduct(laptop, 1);
        assertEquals(900, cart.getTotal(discounts));
    }

    @Test
    void shouldApplyNoneDiscount(){
        List<Discount> discounts = new ArrayList<>();
        cart.addProduct(laptop, 1);
        assertEquals(1000, cart.getTotal(discounts));
    }

    @Test
    void shouldApplyFixedAndPercentageDiscount(){
        Discount fix = new FixedDiscount(100);
        Discount per = new PercentageDiscount(10);
        List<Discount> discounts = List.of(fix,per);
        cart.addProduct(laptop, 1);
        assertEquals(810, cart.getTotal(discounts));
    }

    @Test
    void shouldErrorCauseFixedDiscountIsNegative(){
        assertThrows(IllegalArgumentException.class, 
            () -> new FixedDiscount(-100));
    }

    @Test
    void shouldErrorCausePercentageDiscountIsNegative(){
        assertThrows(IllegalArgumentException.class, 
            () -> new PercentageDiscount(-100));
    }

    @Test
    void shouldRemoveItem(){
        cart.addProduct(laptop, 1);
        cart.removeItem(laptop);
        assertEquals(0, cart.getItems().size());
    }
}
