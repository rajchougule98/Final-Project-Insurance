package com.ihis.admin.restcontroller;

import java.util.List;
import java.util.Map;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ihis.admin.dto.CaseWorkerRequest;
import com.ihis.admin.dto.CaseWorkerResponse;
import com.ihis.admin.resource.CaseWorkerResource;
import com.ihis.admin.service.CaseWorkerService;

import lombok.extern.slf4j.Slf4j;

@RestController
@Validated
@RequestMapping("/admin/caseworkers")
@Slf4j  // Lombok annotation for SLF4J logger
public class CaseWorkerRestController {

    private  CaseWorkerService service;
    @Autowired
    private CaseWorkerResource caseworkerresource;
    public CaseWorkerRestController(CaseWorkerService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> addCaseWorker(@Valid @RequestBody CaseWorkerRequest caseworkerRequest) {
        try {
            log.info("Received request to create case worker: {}", caseworkerRequest);

            // to send request for resource class savecaseworkerinfo 
            CaseWorkerResponse saveCaseWorkerInfo = caseworkerresource.saveCaseWorkerInfo(caseworkerRequest);

            return new ResponseEntity<>(saveCaseWorkerInfo, HttpStatus.CREATED);

        } catch (RuntimeException e) {
            log.error("Error occurred while creating case worker", e);
         
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<CaseWorkerResponse> updateCaseWorker(
            @PathVariable Long id,
            @RequestBody CaseWorkerRequest caseWorkerRequest) {

        try {
            log.debug("Received request to update Case Worker: {}", caseWorkerRequest);

            CaseWorkerResponse updateResponse = caseworkerresource.updateCaseWorker(id, caseWorkerRequest);

            return ResponseEntity.ok(updateResponse);

        } catch (RuntimeException e) {
            log.error("Error updating Case Worker with ID {}. Reason: {}", id, e.getMessage());
            throw e; // Let GlobalExceptionHandler handle it
        }
    }
 // Get only active workers
    @GetMapping
    public ResponseEntity<List<CaseWorkerResponse>> getActiveCaseWorkers() {
        List<CaseWorkerResponse> response = caseworkerresource.getActiveCaseWorkers();
        return ResponseEntity.ok(response);
    }
   @PatchMapping("/{id}")
   public ResponseEntity<CaseWorkerResponse> softdelete(@PathVariable Long id){
	   
	   try {
		   log.debug("Soft Delete Succsefully This Id :{}",id);
		   CaseWorkerResponse softDeleteCaseWorker = caseworkerresource.softDeleteCaseWorker(id);
		   
		   return new ResponseEntity<CaseWorkerResponse>(softDeleteCaseWorker, HttpStatus.ACCEPTED);
	   }catch (RuntimeException e) {
		   log.info("Worker Not Delete Succsefully Error For Soft Delete{}",id);
		   return new ResponseEntity(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
	}
	   
	   
	   
   }
    	
    	
    	
    }

