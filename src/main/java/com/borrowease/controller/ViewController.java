package com.borrowease.controller;

import com.borrowease.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {
    private final ItemRepository itemRepo;
    private final LoanRepository loanRepo;

    public ViewController(ItemRepository i, LoanRepository l) {
        this.itemRepo = i;
        this.loanRepo = l;
    }

    @GetMapping("/")
    public String index() {
        return "index"; // Nanti kita buat file index.html
    }

    @GetMapping("/ui/items")
    public String items(Model model) {
        model.addAttribute("items", itemRepo.findAll());
        return "items"; // Nanti kita buat file items.html
    }

    @GetMapping("/ui/loans")
    public String loans(Model model) {
        model.addAttribute("loans", loanRepo.findAll());
        return "loans"; // Nanti kita buat file loans.html
    }
}