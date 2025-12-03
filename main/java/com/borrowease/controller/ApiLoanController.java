package com.borrowease.controller;

import com.borrowease.entity.Loan;
import com.borrowease.service.LoanService;
import com.borrowease.repository.LoanRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/loans")
public class ApiLoanController {
    private final LoanService loanService;
    private final LoanRepository loanRepo;

    public ApiLoanController(LoanService s, LoanRepository r) {
        this.loanService = s;
        this.loanRepo = r;
    }

    @GetMapping
    public List<Loan> getAll() {
        return loanRepo.findAll();
    }

    @PostMapping
    public Loan create(@RequestBody Map<String, Object> payload) {
        // Ambil data dari JSON
        Long itemId = Long.valueOf(payload.get("itemId").toString());
        Long userId = Long.valueOf(payload.get("userId").toString());
        LocalDate start = LocalDate.parse(payload.get("startDate").toString());
        LocalDate end = LocalDate.parse(payload.get("endDate").toString());

        return loanService.createLoan(itemId, userId, start, end);
    }

    @PutMapping("/{id}/approve")
    public Loan approve(@PathVariable Long id) {
        return loanService.approve(id);
    }

    @PutMapping("/{id}/return")
    public Loan returned(@PathVariable Long id) {
        return loanService.returned(id);
    }
}