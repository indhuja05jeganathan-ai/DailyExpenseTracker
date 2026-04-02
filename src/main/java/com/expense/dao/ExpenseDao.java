package com.expense.dao;

import com.expense.model.Expense;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class ExpenseDao {

    private List<Expense> list = new ArrayList<>();
    private int idCounter = 1;

    // SAVE
    public void save(Expense e) {
        e.setId(idCounter++);
        list.add(e);
    }

    // GET ALL
    public List<Expense> getAllExpenses() {
        return list;
    }

    // GET BY ID
    public Expense get(int id) {
        return list.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // DELETE
    public void delete(int id) {
        list.removeIf(e -> e.getId() == id);
    }

    // UPDATE
    public void update(Expense e) {
        for (Expense ex : list) {
            if (ex.getId() == e.getId()) {
                ex.setName(e.getName());
                ex.setAmount(e.getAmount());
            }
        }
    }
}