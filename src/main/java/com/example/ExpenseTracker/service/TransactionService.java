package com.example.ExpenseTracker.service;

import com.example.ExpenseTracker.model.Transaction;

import java.util.List;

public interface TransactionService {
    Transaction addTransaction(Transaction transaction, String username);
    List<Transaction> getAllTransactions(String username);
    void deleteTransaction(Long id, String username);
}