package com.ihis.admin.dto;

import java.time.LocalDateTime;

import javax.validation.constraints.Future;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import lombok.Data;

@Validated
@Data
public class PlansRequest {
	
	
	@NotBlank(message = "Plan name is mandatory")
	private String planName;

	@NotBlank(message = "Description is mandatory")
	private String description;

	@NotBlank(message = "Active status is mandatory")
	private String activeDeactive;

	@NotNull(message = "Start date is mandatory")
	private LocalDateTime startDate;

	@NotNull(message = "End date is mandatory")
	@Future(message = "End date must be in the future")
	private LocalDateTime endDate;
}
