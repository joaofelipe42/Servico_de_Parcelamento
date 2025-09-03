package model.entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Installment {

	private static DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	private LocalDate duaDate;
	private Double amount;
	
	
	public Installment(LocalDate duaDate, Double amount) {
		super();
		this.duaDate = duaDate;
		this.amount = amount;
	}


	public LocalDate getDuaDate() {
		return duaDate;
	}


	public void setDuaDate(LocalDate duaDate) {
		this.duaDate = duaDate;
	}


	public Double getAmount() {
		return amount;
	}
	
	@Override
	public String toString() {
		return duaDate.format(fmt) + " - " + String.format("%.2f", amount);
 	}
	
}
