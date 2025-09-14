package com.banking.controller;


import javax.validation.Valid;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.banking.dto.*;
import com.banking.entity.Customer;
import com.banking.service.ICustomerService;

@RestController
@CrossOrigin
public class CustomerController {
	@Autowired
	ICustomerService customerServ;
	
	//Add customer
			@PostMapping("/customer/add")
			ResponseEntity<Customer> addCustomer(@Valid @RequestBody Customer cust) {//Request data from body of variable
				Customer newCust = customerServ.addCustomer(cust);
				ResponseEntity<Customer> response = new ResponseEntity<>(newCust, HttpStatus.CREATED);//200 created
				return response;
			};
	//View by user id
			@GetMapping("/customer/viewCustomer/{cusId}")
			ResponseEntity<CustomerUpdateDto> viewCustomerByUserId(@PathVariable long cusId) { //PathVariable read data from URL
				CustomerUpdateDto cusOut = customerServ.viewCustomerByUserId(cusId);
				return new ResponseEntity<>(cusOut, HttpStatus.OK);//200 Ok
			};
			
	//Update by user id
			@PutMapping("/customer/updateCustomer/{cusId}")
			ResponseEntity<Customer> updateCustomerById(@Valid @PathVariable long cusId,@Valid @RequestBody CustomerUpdateDto custDetails) { //PathVariable read data from URL
				Customer cusOut = customerServ.updateCustomerByUserId(cusId, custDetails);
				return new ResponseEntity<>(cusOut, HttpStatus.OK);//200 Ok
			};
}
