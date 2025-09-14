package com.banking.service;

import com.banking.entity.Customer;
import com.banking.dto.*;
public interface ICustomerService {
	public Customer addCustomer(Customer customer);
	public CustomerUpdateDto viewCustomerByUserId(long cusId);
	public Customer updateCustomerByUserId(long cusId, CustomerUpdateDto cus);

}
