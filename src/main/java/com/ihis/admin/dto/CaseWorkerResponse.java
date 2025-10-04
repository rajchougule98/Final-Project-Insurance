package com.ihis.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CaseWorkerResponse {
	
	 
	    private String name;
	    private Integer ssn;
	    private String emailId;
	    private String userName;
	    private String mobileNo;
	    private String activeDeactive;
	    private Integer pincode;
	    private String address;
	}


