package com.example.springbootadr01.service;

import com.example.springbootadr01.model.Item;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ItemService {

    private final Map<Long, Item> items = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong();

    public List<Item> getAllItems() {
        return new ArrayList<>(items.values());
    }

    public Optional<Item> getItemById(Long id) {
        return Optional.ofNullable(items.get(id));
    }

    public Item createItem(Item item) {
        Long id = idCounter.incrementAndGet();
        item.setId(id);
        items.put(id, item);
        return item;
    }

    public void deleteItem(Long id) {
        items.remove(id);
    }
}
