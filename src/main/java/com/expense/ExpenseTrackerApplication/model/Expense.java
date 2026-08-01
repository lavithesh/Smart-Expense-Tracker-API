package com.expense.ExpenseTrackerApplication.model;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
@Setter
@Getter
public class Expense {

	 private Long id;

	    @NotBlank(message = "Title is required")
	    private String title;

	    @NotNull(message = "Amount is required")
	    @Positive(message = "Amount must be greater than zero")
	    private Double amount;

	    @NotBlank(message = "Category is required")
	    private String category;

	    @NotNull(message = "Date is required")
	    private LocalDate date;

		@Override
		public String toString() {
			return "Expense [id=" + id + ", title=" + title + ", amount=" + amount + ", category=" + category
					+ ", date=" + date + "]";
		}
	
}
