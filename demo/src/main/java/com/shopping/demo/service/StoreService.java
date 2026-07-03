package com.shopping.demo.service;

import org.springframework.stereotype.Service;

import com.shopping.demo.store.Store;

@Service
public class StoreService {

    private final Store store = new Store();

    public Store getStore() {
        return store;
    }
}