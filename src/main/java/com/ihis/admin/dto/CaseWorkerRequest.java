package com.ihis.admin.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import lombok.Data;

@Data
public class CaseWorkerRequest {
	
	
	@NotBlank(message = "Name is mandatory")
	private String name;

	@NotNull(message = "SSN is mandatory")
	private Integer ssn;
	@NotBlank(message = "Email is mandatory")
	@Email(message = "Email should be valid")
	private String emailId;

	@Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,20}$", message = "Password must be 8-20 characters long, include at least one digit, one uppercase letter, one lowercase letter, one special character, and have no spaces.")
	private String password;

	@NotBlank(message = "Username is Same as Email Id")
	private String userName;

	@NotNull(message = "Mobile number is mandatory")
	@Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
	private String mobileNo; 

	@NotBlank(message = "Active/Deactive status is mandatory")
	private String activeDeactive;

	@NotNull(message = "Pincode is mandatory")
	@Min(value = 100000, message = "Pincode must be 6 digits")
	@Max(value = 999999, message = "Pincode must be 6 digits")
	private Integer pincode;

	@NotBlank(message = "Address is mandatory")
	private String address;
}
