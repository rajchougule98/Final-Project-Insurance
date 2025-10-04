package com.ihis.admin.resource;

import java.util.List;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.ihis.admin.dto.CaseWorkerRequest;
import com.ihis.admin.dto.CaseWorkerResponse;
import com.ihis.admin.entity.CaseWorker;
import com.ihis.admin.repository.CaseWorkerRepository;
import com.ihis.admin.service.CaseWorkerService;

import lombok.extern.slf4j.Slf4j;


@Slf4j
@Component
public class CaseWorkerResource {

	private CaseWorkerService caseWorService;

	public CaseWorkerResource(CaseWorkerService caseWorService, ModelMapper modelMapper) {
		super();
		this.caseWorService = caseWorService;
		this.modelMapper = modelMapper;
	}

	@Autowired
	private CaseWorkerRepository repo;
	private ModelMapper modelMapper;

	public CaseWorkerResponse saveCaseWorkerInfo(@Valid CaseWorkerRequest caseworkerRequest) {
		try {
			// Convert DTO -> Entity
			CaseWorker caseWorker = modelMapper.map(caseworkerRequest, CaseWorker.class);
			caseWorker.setActiveDeactive("Active");

			// Save Entity
			CaseWorker savedCaseWorker = caseWorService.savecaseWorker(caseWorker);

			// Convert back to DTO
			return modelMapper.map(savedCaseWorker, CaseWorkerResponse.class);

		} catch (RuntimeException e) {
			log.error("Error converting CaseWorkerRequest to CaseWorkerResponse", e);
			throw e; // Bubble up to Controller
		}
	}

	public CaseWorkerResponse updateCaseWorker(Long id, CaseWorkerRequest caseworker) {
        try {
            // Convert DTO -> Entity
            CaseWorker workerEntity = modelMapper.map(caseworker, CaseWorker.class);

            // Call service to update
            CaseWorker updatedWorker = caseWorService.updateCaseWorker(id, workerEntity);

            // Convert back to Response DTO
            return modelMapper.map(updatedWorker, CaseWorkerResponse.class);

        } catch (RuntimeException e) {
            log.error("Failed to update Case Worker with ID {}. Error: {}", id, e.getMessage(), e);
            throw e; // handled by GlobalExceptionHandler
        }
	}

    // Get only active workers
    public List<CaseWorkerResponse> getActiveCaseWorkers() {
        List<CaseWorker> workers = caseWorService.getActiveCaseWorkers();
        return workers.stream()
                      .map(worker -> modelMapper.map(worker, CaseWorkerResponse.class))
                      .collect(Collectors.toList());
    }
    
    
	 public CaseWorkerResponse softDeleteCaseWorker(Long id) {
		 try {
			 caseWorService.softDeleteCaseWorker(id);
		     CaseWorker caseworker=new CaseWorker();
		     caseworker.setActiveDeactive("Inactive");
		     CaseWorkerResponse response = modelMapper.map(caseworker, CaseWorkerResponse.class);
		     log.debug("Delete Succsefully By This Id :{}",id);
		     return response;
		 }catch(RuntimeException e) {
			 log.info("Soft Delete Error For this Id :{}",id);
			 e.getMessage();
			 throw e;
		 }
	    
	    }
}

