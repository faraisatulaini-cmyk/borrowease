package com.borrowease.controller;

import com.borrowease.entity.Item;
import com.borrowease.repository.ItemRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ApiItemController {
    private final ItemRepository repo;

    public ApiItemController(ItemRepository r) {
        this.repo = r;
    }

    @GetMapping
    public List<Item> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Item create(@RequestBody Item item) {
        return repo.save(item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}