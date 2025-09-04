package com.inheritance;

public class SavingAccount extends BankAccount{
//	super();
	
	private double interestRate;
	private double interest;
	public SavingAccount(int accountNumer,double Balance,String customerName,String phoneNumber, double interestRate){
		super( accountNumer, Balance, customerName, phoneNumber);
		this.interestRate=interestRate;
		
		
	}
	public double applyInterest() {
		interest=super.getBalance()*interestRate/100;
		return interest;	 
		
	}
}
