package com.shopping.demo.discount;

public class PercentageDiscount implements Discount {
    private float percent;
    private String type;

    public PercentageDiscount(float percent){
        if(percent>0){
            this.percent = percent;
            this.type = "Percentage";
        }else{
            throw new IllegalArgumentException("Amount cannot be less than 1");
        }
    }
    
    public String getType(){
        return type;
    }

    public float apply(float subtotal){
        return subtotal*((100-percent)/100);
    }

    public float getAmountOfDiscount(){
        return percent;
    }
}
