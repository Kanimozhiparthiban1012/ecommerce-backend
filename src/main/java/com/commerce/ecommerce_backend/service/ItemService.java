package com.commerce.ecommerce_backend.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.commerce.ecommerce_backend.model.Item;

@Service
public class ItemService {

    private final List<Item> items = new ArrayList<>();
    private int currentId = 1;

    public Item addItem(Item item) {
        item.setId(currentId++);
        items.add(item);
        return item;
    }

    public Item getItemById(int id) {
        return items.stream()
                .filter(i -> i.getId() == id)
                .findFirst()
                .orElse(null);
    }
}

