package com.lifebox.service;

import com.lifebox.entity.Item;
import com.lifebox.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    public List<Item> getExpiringWarrantyItems() {
        return itemRepository.findItemsWithWarrantyExpiringSoon();
    }

    public List<Item> getIdleItems() {
        return itemRepository.findByIsIdleTrue();
    }

    public Item createItem(Item item) {
        return itemRepository.save(item);
    }

    public Item updateItem(Long id, Item item) {
        Item existing = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found: " + id));
        existing.setName(item.getName());
        existing.setPurchaseDate(item.getPurchaseDate());
        existing.setPrice(item.getPrice());
        existing.setWarrantyMonths(item.getWarrantyMonths());
        existing.setIsIdle(item.getIsIdle());
        return itemRepository.save(existing);
    }

    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }
}
