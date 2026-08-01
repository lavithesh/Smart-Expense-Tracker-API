package com.expense.ExpenseTrackerApplication.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.expense.ExpenseTrackerApplication.model.Expense;

public class ExpenseServiceTest {

	private ExpenseService expenseService;

    @BeforeEach
    void setUp() {
        expenseService = new ExpenseService();
    }

    @Test
    void testAddExpense() {

        Expense expense = new Expense();
        expense.setTitle("Lunch");
        expense.setAmount(250.0);
        expense.setCategory("Food");
        expense.setDate(LocalDate.of(2026, 8, 1));

        Expense savedExpense = expenseService.addExpense(expense);

        assertNotNull(savedExpense);
        assertEquals(1L, savedExpense.getId());
        assertEquals("Lunch", savedExpense.getTitle());
        assertEquals(250.0, savedExpense.getAmount());
        assertEquals("Food", savedExpense.getCategory());
    }

    @Test
    void testGetAllExpenses() {

        Expense e1 = new Expense();
        e1.setTitle("Lunch");
        e1.setAmount(250.0);
        e1.setCategory("Food");
        e1.setDate(LocalDate.now());

        Expense e2 = new Expense();
        e2.setTitle("Petrol");
        e2.setAmount(500.0);
        e2.setCategory("Travel");
        e2.setDate(LocalDate.now());

        expenseService.addExpense(e1);
        expenseService.addExpense(e2);

        List<Expense> expenses = expenseService.getAllExpenses();

        assertEquals(2, expenses.size());
    }

    @Test
    void testGetExpenseByCategory() {

        Expense e1 = new Expense();
        e1.setTitle("Breakfast");
        e1.setAmount(100.0);
        e1.setCategory("Food");
        e1.setDate(LocalDate.now());

        Expense e2 = new Expense();
        e2.setTitle("Bus");
        e2.setAmount(50.0);
        e2.setCategory("Travel");
        e2.setDate(LocalDate.now());

        expenseService.addExpense(e1);
        expenseService.addExpense(e2);

        List<Expense> foodExpenses = expenseService.getExpenseByCategory("Food");

        assertEquals(1, foodExpenses.size());
        assertEquals("Food", foodExpenses.get(0).getCategory());
    }

    @Test
    void testGetTotalExpenses() {

        Expense e1 = new Expense();
        e1.setTitle("Lunch");
        e1.setAmount(200.0);
        e1.setCategory("Food");
        e1.setDate(LocalDate.now());

        Expense e2 = new Expense();
        e2.setTitle("Fuel");
        e2.setAmount(300.0);
        e2.setCategory("Travel");
        e2.setDate(LocalDate.now());

        expenseService.addExpense(e1);
        expenseService.addExpense(e2);

        double total = expenseService.getTotalExpenses();

        assertEquals(500.0, total);
    }

    @Test
    void testGetTotalByCategory() {

        Expense e1 = new Expense();
        e1.setTitle("Breakfast");
        e1.setAmount(100.0);
        e1.setCategory("Food");
        e1.setDate(LocalDate.now());

        Expense e2 = new Expense();
        e2.setTitle("Lunch");
        e2.setAmount(150.0);
        e2.setCategory("Food");
        e2.setDate(LocalDate.now());

        Expense e3 = new Expense();
        e3.setTitle("Bus");
        e3.setAmount(50.0);
        e3.setCategory("Travel");
        e3.setDate(LocalDate.now());

        expenseService.addExpense(e1);
        expenseService.addExpense(e2);
        expenseService.addExpense(e3);

        double total = expenseService.getTotalByCategory("Food");

        assertEquals(250.0, total);
    }

    @Test
    void testDeleteExpense() {

        Expense expense = new Expense();
        expense.setTitle("Dinner");
        expense.setAmount(300.0);
        expense.setCategory("Food");
        expense.setDate(LocalDate.now());

        Expense savedExpense = expenseService.addExpense(expense);

        boolean deleted = expenseService.deleteExpense(savedExpense.getId());

        assertTrue(deleted);
        assertEquals(0, expenseService.getAllExpenses().size());
    }
}
