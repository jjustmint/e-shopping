package com.shopping.demo.cart;

import java.util.ArrayList;
import java.util.List;

import com.shopping.demo.discount.Discount;
import com.shopping.demo.product.Product;

public class Cart {
    private final List<CartItem> items;

    public Cart() {
        items = new ArrayList<>();
    }

    public void addProduct(Product product, int amount){
        boolean isExisted = false;
        if(amount<=0){
            throw new IllegalArgumentException("Amount cannot be less than 1");
        }
        for(CartItem item: items){
            if(item.getProduct().equals(product)){
                item.addMore(amount);
                isExisted = true;
            }
        }
        if(!isExisted){
            items.add(new CartItem(product, amount));
        }
    }

    public List<CartItem> getItems(){
        return items;
    }

    public float getSubTotal(){
        float total = 0;
        for(CartItem item:items){
            total += item.getProduct().getPrice() * item.getAmount();
        }
        return total;
    }

    public float getTotal(List<Discount> discounts){
        float total = getSubTotal();
        for(Discount discount:discounts){
                total = discount.apply(total);
            }
        return total;
    }

    public void removeItem(Product product){
        items.removeIf(
            item -> item.getProduct().equals(product)
        );
    }

    public void decreaseAmount(Product product, int amount){
        for (CartItem item : items) {
            if (item.getProduct().equals(product)) {
                item.decreaseAmount(amount);
                if (item.getAmount() <= 0) {
                    items.remove(item);
                }
                break;
            }
        }
    }

    public void clearItems(){
        items.clear();
    }
}
