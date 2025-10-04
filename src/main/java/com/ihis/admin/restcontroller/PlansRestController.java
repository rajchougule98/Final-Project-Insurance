package com.ihis.admin.restcontroller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ihis.admin.dto.PlansRequest;
import com.ihis.admin.dto.PlansResponseDto;
import com.ihis.admin.service.PlansService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/admin/plans")
public class PlansRestController {

	@Autowired
	private PlansService service;

	@PostMapping
	public ResponseEntity<PlansResponseDto> addPlans(@RequestBody PlansRequest request) {

		PlansResponseDto response = service.createPlan(request);

		log.info("Plan Is Create Succsefull :");
		return new ResponseEntity<PlansResponseDto>(response, HttpStatus.CREATED);

	}

	@DeleteMapping("/{id}")
	public String deletePlan(@PathVariable Integer id) {

		// Parmant Delete By this Id
		service.deletePlan(id);
		log.debug("Delete Succesfully For This Id :{}", id);
		return "Delete Succesfully";

	}

	@GetMapping
	public ResponseEntity<List<PlansResponseDto>> getAllPlans() {
		List<PlansResponseDto> plans = service.getAllPlans();
		return ResponseEntity.ok(plans);
	}
	// Single plan Search 
	@GetMapping("/{id}")
    public ResponseEntity<PlansResponseDto> getPlanById(@PathVariable Integer id) {
        PlansResponseDto plan = service.getPlanById(id);
        return ResponseEntity.ok(plan);
    }
	
	 
    @PatchMapping("/{id}")
    public ResponseEntity<String> updatePlanStatus(@PathVariable Integer id) {
        String message = service.updatePlanStatus(id);
        return ResponseEntity.ok(message);
    }
    // Update Plan
    @PutMapping("/{id}")
    public ResponseEntity<PlansResponseDto> updatePlan(
            @PathVariable Integer id,
            @Valid @RequestBody PlansRequest planRequest) {

        PlansResponseDto updatedPlan = service.updatePlan(id, planRequest);
        return ResponseEntity.ok(updatedPlan);
    }
	
	
	
	
	
	
	
}
