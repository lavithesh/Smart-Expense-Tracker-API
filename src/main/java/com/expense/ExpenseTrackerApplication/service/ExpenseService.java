package com.expense.ExpenseTrackerApplication.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.expense.ExpenseTrackerApplication.model.Expense;

import jakarta.validation.Valid;
@Service
public class ExpenseService {
	
	private final List<Expense> expenses=new ArrayList<>();
	private Long currentId=1L;

	public Expense addExpense(@Valid Expense expense) {
	    expense.setId(currentId++);
	    expenses.add(expense);
	    return expense;
	}

	
	public double getTotalExpenses() {
		return expenses.stream().mapToDouble(Expense::getAmount).sum();
	}

	public double getTotalByCategory(String category) {
		return expenses.stream().filter(e -> e.getCategory().equalsIgnoreCase(category)).mapToDouble(Expense::getAmount).sum();
	}

	public boolean deleteExpense(Long id) {
		// TODO Auto-generated method stub
		return expenses.removeIf(expense -> expense.getId().equals(id));
	}


	public List<Expense> getExpenseByCategory(String category) {
		// TODO Auto-generated method stub
		return expenses.stream().filter(e -> e.getCategory().equalsIgnoreCase(category)).collect(Collectors.toList());
	}


	public List<Expense> getAllExpenses() {
		return expenses;
	}

	
}
