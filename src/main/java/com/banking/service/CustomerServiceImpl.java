package com.banking.service;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.banking.dto.*;
import com.banking.entity.Customer;
import com.banking.exceptions.CustomerNotFoundException;
import com.banking.repository.ICustomerRepository;

@Service
public class CustomerServiceImpl implements ICustomerService {

	@Autowired
	ICustomerRepository customerRepo;
	
	//Creating customer service method
	@Override
	public Customer addCustomer(Customer customer) {
		Customer cust = customerRepo.save(customer); 
		return cust;
	}

	//View customer service method
	@Override
	public CustomerUpdateDto viewCustomerByUserId(long cusId) {
		Optional<Customer> op = customerRepo.findById(cusId);
		CustomerUpdateDto cust=new CustomerUpdateDto();
		Customer cus = new Customer();
		if (op.isPresent()) {
			cus=op.get();
			cust.setFirstName(cus.getFirstName());
			cust.setLastName(cus.getLastName());
			cust.setDateOfBirth(cus.getDateOfBirth());
			cust.setAadharNo(cus.getAadharNo());
			cust.setPanNo(cus.getPanNo());
			cust.setAddress(cus.getAddress());
			cust.setCity(cus.getCity());
			cust.setState(cus.getState());
			cust.setCountry(cus.getCountry());
			cust.setPinCode(cus.getPinCode());
			cust.setEmailId(cus.getEmailId());
			cust.setMobileNo(cus.getMobileNo());
			
		}
			else {
			// If given id doesn't match it will throw Customer not found exception
			throw new CustomerNotFoundException("Customer not found with given id: " + cusId);
		}
		return cust;
	}

	@Override
	public Customer updateCustomerByUserId(long cusId, CustomerUpdateDto custDetails) {
		Optional<Customer> op = customerRepo.findById(cusId);
		Customer cust=null;
		if (op.isPresent()) {
			cust = op.get();
			cust.setFirstName(custDetails.getFirstName());
			cust.setLastName(custDetails.getLastName());
			cust.setDateOfBirth(custDetails.getDateOfBirth());
			cust.setAadharNo(custDetails.getAadharNo());
			cust.setPanNo(custDetails.getPanNo());
			cust.setAddress(custDetails.getAddress());
			cust.setCity(custDetails.getCity());
			cust.setState(custDetails.getState());
			cust.setCountry(custDetails.getCountry());
			cust.setPinCode(custDetails.getPinCode());
			cust.setEmailId(custDetails.getEmailId());
			cust.setMobileNo(custDetails.getMobileNo());
			customerRepo.save(cust);
		}
		else {
			// If given id doesn't match it will throw Customer not found exception
			throw new CustomerNotFoundException("Customer not found with given id: " + cusId);
		}
		
		
		return cust;
	}

}
