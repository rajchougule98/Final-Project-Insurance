package com.ihis.admin.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class PlansResponseDto {
	private String planName;
	private String description;
	private String activeDeactive;
	private LocalDateTime startDate;
	private LocalDateTime endDate;
}
