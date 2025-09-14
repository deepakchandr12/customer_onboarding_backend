package com.banking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.banking.entity.DisburseLoan;

@Repository
public interface IDisburseLoanRepository extends JpaRepository<DisburseLoan, Long> {

}
