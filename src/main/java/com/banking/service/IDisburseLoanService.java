package com.banking.service;

import com.banking.entity.DisburseLoan;

public interface IDisburseLoanService {

	//abstract methods
	 String disburseLoan(DisburseLoan values);
	 DisburseLoan disburseLoans(DisburseLoan values);
}
