package com.shopping.demo.discount;

public class FixedDiscount implements Discount {
    private float amount;
    private String type;

    public FixedDiscount(float amount){
        if(amount>0){
            this.amount = amount;
            this.type = "Fixed";
        }else{
            throw new IllegalArgumentException("Amount cannot be less than 1");
        }
    }

    public String getType(){
        return type;
    }

    public float apply(float subtotal){
        return subtotal-amount;
    }

    public float getAmountOfDiscount(){
        return amount;
    }
}
