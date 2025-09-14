package com.banking.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import com.banking.entity.DisburseLoan;
import com.banking.service.IDisburseLoanService;

@RestController
@CrossOrigin
public class DisburseLoanController {

	@Autowired
	IDisburseLoanService disbServ;
	
	//disbursing loan
		@PostMapping("/loan/disburse")
		ResponseEntity<String> disburseLoan(@RequestBody DisburseLoan values)
		{
			
			String messg = disbServ.disburseLoan(values);
			return new ResponseEntity<>(messg,HttpStatus.CREATED);
		};
		@PostMapping("/loan/disburseloa")
		ResponseEntity<DisburseLoan> disburseLoans(@RequestBody DisburseLoan values)
		{
			
			DisburseLoan messg = disbServ.disburseLoans(values);
			return new ResponseEntity<>(messg,HttpStatus.CREATED);
		};
}

