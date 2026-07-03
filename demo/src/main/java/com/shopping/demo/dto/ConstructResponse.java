package com.shopping.demo.dto;

public record ConstructResponse(
    boolean success,
    String msg,
    Object data
) {}
