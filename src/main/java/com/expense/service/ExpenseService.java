package com.expense.service;

import com.expense.dao.ExpenseDao;
import com.expense.model.Expense;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseDao dao;

    public void save(Expense e) {
        dao.save(e);
    }

    public List<Expense> getAllExpenses() {
        return dao.getAllExpenses();
    }

    public Expense get(int id) {
        return dao.get(id);
    }

    public void delete(int id) {
        dao.delete(id);
    }

    public void update(Expense e) {
        dao.update(e);
    }
}