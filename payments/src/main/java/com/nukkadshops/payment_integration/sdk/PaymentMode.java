package com.nukkadshops.payment_integration.sdk;

public enum PaymentMode{
    UPI("10"),
    CARD("1");
    private final String c;
    PaymentMode(String c){
        this.c=c;
    }
    public String getCode(){
        return c;
    }
}
