package com.banking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.entity.DisburseLoan;
import com.banking.repository.IDisburseLoanRepository;

@Service
public class DisburseLoanServiceImpl implements IDisburseLoanService {

	@Autowired
	IDisburseLoanRepository disbRepo;
	
    //disbursing amount to account
	@Override
	public String disburseLoan(DisburseLoan values) {
		// TODO Auto-generated method stub
		
		return "Successfully added";
	}

	@Override
	public DisburseLoan disburseLoans(DisburseLoan values) {
		// TODO Auto-generated method stub
		return null;
	}

}
