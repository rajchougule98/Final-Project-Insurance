package com.ihis.admin.service;

import java.util.List;

import javax.validation.Valid;

import com.ihis.admin.dto.PlansRequest;
import com.ihis.admin.dto.PlansResponseDto;

public interface PlansService {

	PlansResponseDto createPlan(PlansRequest request);

	String deletePlan(Integer id);

	List<PlansResponseDto> getAllPlans();

	PlansResponseDto getPlanById(Integer id);

	String updatePlanStatus(Integer id);

	PlansResponseDto updatePlan(Integer id, @Valid PlansRequest planRequest);

}
