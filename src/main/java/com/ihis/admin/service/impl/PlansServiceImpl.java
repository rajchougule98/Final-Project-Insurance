package com.ihis.admin.service.impl;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.ihis.admin.dto.PlansRequest;
import com.ihis.admin.dto.PlansResponseDto;
import com.ihis.admin.entity.Plans;
import com.ihis.admin.repository.PlansRepository;
import com.ihis.admin.service.PlansService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PlansServiceImpl implements PlansService {

	private static final Object PlansResponseDto = null;
	private PlansRepository repo;
	private ModelMapper modelMapper;

	public PlansServiceImpl(PlansRepository repo, ModelMapper modelMapper) {
		super();
		this.repo = repo;
		this.modelMapper = modelMapper;
	}

	@Override
	public PlansResponseDto createPlan(PlansRequest request) {

		boolean exists = repo.existsByPlanName(request.getPlanName());
		if (exists) {
			log.warn("Plan  already exists", request.getPlanName());

			throw new IllegalArgumentException("Plan  already exists :{}");
		}
		log.debug("Saving Plans: {}", request);

		Plans plans = modelMapper.map(request, Plans.class);
		plans.setActiveDeactive("Active");
		PlansResponseDto responseDto = modelMapper.map(plans, PlansResponseDto.class);
		log.debug("Plans Create Succesfully :{}", plans.getPlanName());

		repo.save(plans);

		return responseDto;
	}

	//Parment Delte Method
	@Override
	public String deletePlan(Integer id) {
		Plans plan = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Plan not found with ID: " + id));

		repo.deleteById(id);

		log.info("Plan with ID {} marked as Delete", id);
		return "Plan deactivated successfully (Parment delete).";
	}

	@Override
	public List<PlansResponseDto> getAllPlans() {
	    try {
	        List<Plans> plansList = repo.findByActiveDeactiveIgnoreCase("Active");

	        if (plansList.isEmpty()) {
	            log.warn("No active plans found in the database");
	            return Collections.emptyList();
	        }

	        List<PlansResponseDto> responseList = plansList.stream()
	                .map(plan -> modelMapper.map(plan, PlansResponseDto.class))
	                .collect(Collectors.toList());

	        log.info("Fetched {} active plans successfully", responseList.size());
	        return responseList;

	    } catch (RuntimeException e) {
	        log.error("Error fetching active plans: {}", e.getMessage());
	        throw new RuntimeException("Unable to fetch active plans", e);
	    }
	}


	@Override
	public PlansResponseDto getPlanById(Integer id) {
	    Plans plan = repo.findById(id)
	            .filter(p -> "Active".equalsIgnoreCase(p.getActiveDeactive())) // Only Active plans
	            .orElseThrow(() -> new IllegalArgumentException("Active plan not found with ID: " + id));

	    log.info("Fetched plan with ID: {}", id);
	    return modelMapper.map(plan, PlansResponseDto.class);
	}


	@Override
	public String updatePlanStatus(Integer id) {
		Plans plan = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Plan not found with ID: " + id));

		plan.setActiveDeactive("Deactive");

	
		repo.save(plan);

		log.info("Plan with ID {} updated to status: {}", id);
		return "Plan " + plan.getActiveDeactive() + " successfully.";
	}
	 @Override
	    public PlansResponseDto updatePlan(Integer id, PlansRequest planRequest) {
	        Plans existingPlan = repo.findById(id)
	                .orElseThrow(() -> new IllegalArgumentException("Plan not found with ID: " + id));

	      Plans plans = modelMapper.map(planRequest, Plans.class);

	      	plans.setActiveDeactive("Active");
	        Plans savedPlan = repo.save(plans);
	      
	      

	        log.info("Plan with ID {} updated successfully", id);
	        return modelMapper.map(savedPlan, PlansResponseDto.class);
	    }
}
