package com.inheritance.tester;


import com.inheritance.BankAccount;
import com.inheritance.SavingAccount;
import com.inheritance.CurrentAccount;

public class TestClass {

	public static void main(String[] args) {
		SavingAccount s1=new SavingAccount(2,1000,"Atul","7054",5.00);
		CurrentAccount c1 = new CurrentAccount(2,-1000,"Hardik","9998",5100);
		System.out.println(s1.applyInterest());
		System.out.print(c1.overDraftFacility());
		

	}

}
