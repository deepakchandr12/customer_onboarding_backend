package com.banking.entity;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Entity
@Data
public class DisburseLoan {

	@Id
	private long transactionId;
	private long loanAmount;
	private LocalDate transactionDate;
}
