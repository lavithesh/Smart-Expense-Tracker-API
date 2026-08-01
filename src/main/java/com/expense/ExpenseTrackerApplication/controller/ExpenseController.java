package com.expense.ExpenseTrackerApplication.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expense.ExpenseTrackerApplication.model.Expense;
import com.expense.ExpenseTrackerApplication.service.ExpenseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

	private final ExpenseService expenseService;
	
	public ExpenseController(ExpenseService expenseService) {
		this.expenseService=expenseService;
	}
	
	
	@PostMapping
	public ResponseEntity<Expense> addExpense(@Valid @RequestBody Expense expense){
		Expense saveExpense = expenseService.addExpense(expense);
		return new ResponseEntity<>(saveExpense,HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Expense>> getAllExpense()
	{	
		return ResponseEntity.ok(expenseService.getAllExpenses());
		}
	
	@GetMapping("/category/{category}")
	public ResponseEntity<List<Expense>> getExpenseByCategory(@PathVariable String category){
		return ResponseEntity.ok(expenseService.getExpenseByCategory(category));
	}
	
	@GetMapping("/total")
	public ResponseEntity<Map<String,Double>> getTotalExpense(){
		double total=expenseService.getTotalExpenses();
		return ResponseEntity.ok(Map.of("total",total));
	}
	
	@GetMapping("/total/{category}")
	public ResponseEntity<Map<String, Object>> getTotalByCategory(@PathVariable String category){
		 double total = expenseService.getTotalByCategory(category);

	        return ResponseEntity.ok(
	                Map.of("category", category,"total", total )
	        );
	}
	
	 @DeleteMapping("/{id}")
	    public ResponseEntity<String> deleteExpense(@PathVariable Long id) {
	        boolean deleted = expenseService.deleteExpense(id);

	        if (deleted) {
	            return ResponseEntity.ok("Expense deleted successfully.");
	        } else {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body("Expense not found.");
	        }
	    }
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
}
