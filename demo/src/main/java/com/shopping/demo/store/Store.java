package com.shopping.demo.store;

import java.util.ArrayList;
import java.util.List;

import com.shopping.demo.discount.Discount;
import com.shopping.demo.discount.FixedDiscount;
import com.shopping.demo.discount.PercentageDiscount;
import com.shopping.demo.product.Product;

public class Store {
    List<Stock> stocks;
    List<Discount> discounts;

    public Store(){
        stocks = new ArrayList<>();
        discounts = new ArrayList<>();
    }

    public void addProduct(Product product, int quantity){
        stocks.add(new Stock(product, quantity));
    }

    public Product findProductByName(String name){
        for(Stock stock: stocks){
            if(stock.getProduct().getName().equals(name)){
                return stock.getProduct();
            }
        }
        throw new IllegalArgumentException("There is no product");
    }

    public void setQuantityOfStock(Product product, int quantity){
        for(Stock stock: stocks){
            if(stock.getProduct().equals(product)){
                stock.setQuantity(quantity);
            }
        }
    }

    public void reduceStock(Product product, int amount){
        for(Stock stock:stocks){
            if(stock.getProduct().equals(product)){
                int temp = stock.getQuantity() - amount;
                stock.setQuantity(temp);
            }
        }
    }

    public void addFixedDiscount(float amount){
        discounts.add(new FixedDiscount(amount));
    }

    public void addPercentageDiscount(float percent){
        discounts.add(new PercentageDiscount(percent));
    }

    public List<Stock> getStocks(){
        return stocks;
    }

    public List<Discount> getDiscounts(){
        return discounts;
    }

}
