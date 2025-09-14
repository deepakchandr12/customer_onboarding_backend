package com.banking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.banking.entity.Customer;

public interface ICustomerRepository extends JpaRepository<Customer, Long> {

}
