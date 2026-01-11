package com.DTO;

import java.util.UUID;

import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
public class Finance {
 
	private UUID id;
    private String name;
    private int salary;
    private int total_expenditure_in_month;
    private int total_expenditure_in_year;
    private int total_balance_in_month;
    private int total_balance_in_year;
    private int total_savings_in_month;
    private int total_savings_in_year;
	public Finance(UUID id, String name, int salary, int total_expenditure_in_month, int total_expenditure_in_year,
			int total_balance_in_month, int total_balance_in_year, int total_savings_in_month,
			int total_savings_in_year) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.total_expenditure_in_month = total_expenditure_in_month;
		this.total_expenditure_in_year = total_expenditure_in_year;
		this.total_balance_in_month = total_balance_in_month;
		this.total_balance_in_year = total_balance_in_year;
		this.total_savings_in_month = total_savings_in_month;
		this.total_savings_in_year = total_savings_in_year;
		
		
	}

    
    
    

    
    
}
