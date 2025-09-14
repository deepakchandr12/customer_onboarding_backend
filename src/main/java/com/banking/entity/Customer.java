package com.banking.entity;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.validation.constraints.Digits;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import lombok.Data;

@Entity
@Data
public class Customer {
	@Id
	@GeneratedValue
	private long cusId;
	
	@NotNull(message="First name must not null.")
	@NotEmpty(message= "First name must not Empty.")
    @NotBlank(message="First name must not Blank.")
	private String firstName;
	
	@NotEmpty(message= "Last name must not Empty.")
    @NotNull(message="Last name must not null.")
    @NotBlank(message="Last name must not Blank.")
	private String lastName;
	
	private LocalDate dateOfBirth;
//	@Digits(integer=4,fraction=0,message="Aadhar no should be 12 character long"
//	@Range(min = 12,max= 12, message = "Aadhar no should be exact 12 characters." )
//	@Size(min=12,max=12,message="required")  
//	@Length(min = 3, max = 15)
//	@Size(max = 5, message = "A persons name must not be longer than 5 characters.")
	@Pattern(regexp="^[0-9]{4}[0-9]{4}[0-9]{4}$", message = "Aadhar no should be 12 digits")
//	@Min(value)
//	@Max(value=12)
    private String aadharNo;
	@Pattern(regexp="[A-Z]{5}[0-9]{4}[A-Z]{1}", message = "Enter valid pan card no")
	@NotEmpty(message= "Pan no must not Empty.")
    @NotNull(message="Pan no must not null.")
    @NotBlank(message="Pan no must not Blank.")
    private String panNo;
	@NotEmpty(message= "Address must not Empty.")
    @NotNull(message="Address must not null.")
    @NotBlank(message="Address must not Blank.")
    private String address;
//	@NotEmpty(message= "City must not Empty.")
//  @NotNull(message="City must not null.")
//  @NotBlank(message="City must not Blank.")
  private String city;
	@NotEmpty(message= "State must not Empty.")
    @NotNull(message="State must not null.")
    @NotBlank(message="State must not Blank.")
	private String state;
	@NotEmpty(message= "Country must not Empty.")
    @NotNull(message="Country must not null.")
    @NotBlank(message="Country must not Blank.")
	private String country;
	@Min(value=100000,message = "Pin code should be exact 6 characters.")
	@Max(value=999999,message = "Pin code should be exact 6 characters.")
	private long pinCode;
//	@NotEmpty(message= "Email must not Empty.")
//    @NotNull(message="Email must not null.")
//	@Email(message = "Email is not valid", regexp = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$v")
	private String emailId;
//	@Range(min = 10,max= 10, message = "Mobile No should be exact 10 characters." )
	@Min(value=1000000000,message="Mobile no should be 12 character long")
	@Digits(integer=10,fraction=0,message="Mobile no should be 10 character long")
 	private long mobileNo;
	

}
