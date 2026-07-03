package com.shopping.demo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopping.demo.discount.Discount;
import com.shopping.demo.discount.FixedDiscount;
import com.shopping.demo.discount.PercentageDiscount;
import com.shopping.demo.dto.AddDiscountRequest;
import com.shopping.demo.dto.AddProductRequest;
import com.shopping.demo.dto.ConstructResponse;
import com.shopping.demo.dto.FindProductByNameRequest;
import com.shopping.demo.dto.ProductRequest;
import com.shopping.demo.product.Product;
import com.shopping.demo.service.StoreService;
import com.shopping.demo.store.Stock;
import com.shopping.demo.store.Store;


@RestController

@RequestMapping("/store")
public class StoreController {
    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }
    
    @PostMapping("/addproduct")
    public ConstructResponse addProduct(
        @RequestBody AddProductRequest req
    ) {
        Product product = new Product(req.name(), req.price());
        Store store = storeService.getStore();
        store.addProduct(product, req.quantity());
        return new ConstructResponse(
            true,
            "success",
            null
        );
    }

    @PostMapping("/findproductbyname")
    public ConstructResponse findProductByName(@RequestBody FindProductByNameRequest req) {
        Store store = storeService.getStore();
        Product product = store.findProductByName(req.name());
        
        return new ConstructResponse(
            true,
            "success",
            product
        );
    }

    @PostMapping("/setquantityofstock")
    public ConstructResponse setQuantityOfStock(@RequestBody ProductRequest req) {
        Store store = storeService.getStore();
        Product product = store.findProductByName(req.name());
        if(product!=null){
            store.setQuantityOfStock(product, req.amount());
            return new ConstructResponse(
                true,
                "success",
                null
            );
        }
        return new ConstructResponse(
            false,
            "failed",
            null
        );
    }

    @PostMapping("/addfixeddiscount")
    public ConstructResponse addFixedDiscount(@RequestBody AddDiscountRequest req) {
        if(req.num()>0){
            Discount discount = new FixedDiscount(req.num());
            Store store = storeService.getStore();
            store.addFixedDiscount(req.num());
            return new ConstructResponse(
                true,
                "success",
                discount
            );
        }
        return new ConstructResponse(
            false,
            "failed",
            null
        );
    }
    
    @PostMapping("/addpercentagediscount")
    public ConstructResponse addPercentageDiscount(@RequestBody AddDiscountRequest req) {
        if(req.num()>0){
            Discount discount = new PercentageDiscount(req.num());
            Store store = storeService.getStore();
            store.addPercentageDiscount(req.num());
            return new ConstructResponse(
                true,
                "success",
                discount
            );
        }
        return new ConstructResponse(
            false,
            "failed",
            null
        );
    }
    
    @GetMapping("/getallstocks")
    public ConstructResponse getAllStocks() {
        Store store = storeService.getStore();
        List<Stock> stocks = store.getStocks();
        return new ConstructResponse(
            true,
            "success",
            stocks
        );
    }
    
    @GetMapping("/getalldiscounts")
    public ConstructResponse getAllDiscounts() {
        Store store = storeService.getStore();
        List<Discount> discounts = store.getDiscounts();
        return new ConstructResponse(
            true,
            "success",
            discounts
        );
    }
}
