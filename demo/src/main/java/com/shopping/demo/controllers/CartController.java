package com.shopping.demo.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopping.demo.cart.Cart;
import com.shopping.demo.customer.Customer;
import com.shopping.demo.discount.Discount;
import com.shopping.demo.discount.FixedDiscount;
import com.shopping.demo.discount.PercentageDiscount;
import com.shopping.demo.dto.addItemRequest;
import com.shopping.demo.dto.CartResponse;
import com.shopping.demo.dto.ConstructResponse;
import com.shopping.demo.dto.getTotalRequest;
import com.shopping.demo.dto.removeItemRequest;
import com.shopping.demo.product.Product;
import com.shopping.demo.service.StoreService;
import com.shopping.demo.store.Store;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController

@RequestMapping("/cart")
public class CartController {
        
    private final Customer customer =
        new Customer("Petch", "test@test.com");
        
    private final StoreService storeService;

    public CartController(StoreService storeService) {
        this.storeService = storeService;
    }

    @PostMapping("/additem")
    public ConstructResponse addProduct(@RequestBody addItemRequest req) {
        Store store = storeService.getStore();
        Cart cart = customer.getCart();
        Product product = store.findProductByName(req.name());
        cart.addProduct(product, req.amount());
        return new ConstructResponse(
            true,
            "success",
            new CartResponse(cart.getItems(), cart.getSubTotal())
        );
    }

    @PostMapping("/decreaseitem")
    public ConstructResponse decreaseProduct(@RequestBody addItemRequest req) {
        Store store = storeService.getStore();
        Cart cart = customer.getCart();
        Product product = store.findProductByName(req.name());
        cart.decreaseAmount(product, req.amount());
        return new ConstructResponse(
            true,
            "success",
            new CartResponse(cart.getItems(), cart.getSubTotal())
        );
    }
    
    @PostMapping("/removeitem")
    public ConstructResponse removeProduct(@RequestBody removeItemRequest req) {
        Store store = storeService.getStore();
        Cart cart = customer.getCart();
        Product product = store.findProductByName(req.name());
        cart.removeItem(product);
        return new ConstructResponse(
            true,
            "success",
            new CartResponse(cart.getItems(), cart.getSubTotal())
        );
    }

    @GetMapping("/getitems")
    public ConstructResponse getItems() {
        return new ConstructResponse(
            true,
            "success",
            customer.getCart().getItems()
        );
    }
    
    @PostMapping("/gettotal")
    public ConstructResponse getTotal(@RequestBody List<getTotalRequest> requests){

        // It supposes to call the discounts from customer but i dont have time TT
        List<Discount> discounts = new ArrayList<>();

        for(getTotalRequest request: requests){
            if(request.type().equals("FixedDiscount")){
                discounts.add(new FixedDiscount(request.value()));
            }
            if(request.type().equals("PercentageDiscount")){
                discounts.add(new PercentageDiscount(request.value()));
            }
        }

        return new ConstructResponse(
            true,
            "success",
            customer.getCart().getTotal(discounts)
        );
    }

    @DeleteMapping("/clearItems")
    public ConstructResponse clearItems(){
        Cart cart = customer.getCart();
        cart.clearItems();
        return new ConstructResponse(
            true,
            "success",
            new CartResponse(cart.getItems(), cart.getSubTotal())
        );
    }
    
}
