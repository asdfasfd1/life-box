package com.lifebox.controller;

import com.lifebox.entity.Item;
import com.lifebox.repository.ItemRepository;
import com.lifebox.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    @Autowired
    private ItemService itemService;
    @Autowired
    private ItemRepository itemRepository;

    @GetMapping
    public List<Item> listAll() {
        return itemRepository.findAll();
    }

    @PostMapping
    public Item create(@RequestBody Item item) {
        return itemService.createItem(item);
    }

    @PutMapping("/{id}")
    public Item update(@PathVariable Long id, @RequestBody Item item) {
        return itemService.updateItem(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        itemService.deleteItem(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/warranty-expiring")
    public List<Item> warrantyExpiring() {
        return itemService.getExpiringWarrantyItems();
    }

    @GetMapping("/idle")
    public List<Item> idleItems() {
        return itemService.getIdleItems();
    }
}
