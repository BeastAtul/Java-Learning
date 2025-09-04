package com.inheritance;

public class CurrentAccount extends BankAccount {
	private int overDraftLimit;
	public CurrentAccount(int accountNumer,double Balance,String customerName,String phoneNumber,int overDraftLimit){
		super( accountNumer, Balance, customerName, phoneNumber);
		this.overDraftLimit=overDraftLimit;
	}
	public String overDraftFacility() {
		
		if(super.getBalance()<0) {
			return "OverDraftLimit reached";
			
		}
		if(super.getBalance()<this.overDraftLimit) {
			return "Withdraw failed";
		}
		return "In limit";
		
		
	}

}
