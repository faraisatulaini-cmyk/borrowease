package com.borrowease.service;

import com.borrowease.entity.*;
import com.borrowease.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
@Transactional
public class LoanService {
    private final LoanRepository loanRepo;
    private final ItemRepository itemRepo;
    private final UserRepository userRepo;

    public LoanService(LoanRepository l, ItemRepository i, UserRepository u) {
        this.loanRepo = l;
        this.itemRepo = i;
        this.userRepo = u;
    }

    public Loan createLoan(Long itemId, Long userId, LocalDate start, LocalDate end) {
        Item item = itemRepo.findById(itemId).orElseThrow(() -> new RuntimeException("Item not found"));
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        String initialStatus = "PENDING";
        if (item.getStock() <= 0) {
            initialStatus = "REJECTED";
        }

        // KITA GANTI CARA BIKIN OBJECTNYA (MANUAL)
        Loan loan = new Loan();
        loan.setItem(item);
        loan.setUser(user);
        loan.setStartDate(start);
        loan.setEndDate(end);
        loan.setStatus(initialStatus);

        return loanRepo.save(loan);
    }

    public Loan approve(Long loanId) {
        Loan loan = loanRepo.findById(loanId).orElseThrow();

        if (!"PENDING".equalsIgnoreCase(loan.getStatus())) {
            throw new RuntimeException("Loan is not pending");
        }

        Item item = loan.getItem();
        if (item.getStock() <= 0) {
            loan.setStatus("REJECTED");
            return loanRepo.save(loan);
        }

        item.setStock(item.getStock() - 1);
        itemRepo.save(item);

        loan.setStatus("APPROVED");
        return loanRepo.save(loan);
    }

    public Loan returned(Long loanId) {
        Loan loan = loanRepo.findById(loanId).orElseThrow();

        if (!"APPROVED".equalsIgnoreCase(loan.getStatus())) {
            throw new RuntimeException("Loan was not approved");
        }

        Item item = loan.getItem();
        item.setStock(item.getStock() + 1);
        itemRepo.save(item);

        loan.setStatus("RETURNED");
        return loanRepo.save(loan);
    }
}