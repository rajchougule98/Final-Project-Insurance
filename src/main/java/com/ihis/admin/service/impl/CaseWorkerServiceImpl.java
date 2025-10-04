package com.ihis.admin.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ihis.admin.dto.CaseWorkerRequest;
import com.ihis.admin.dto.CaseWorkerResponse;
import com.ihis.admin.entity.CaseWorker;
import com.ihis.admin.repository.CaseWorkerRepository;
import com.ihis.admin.service.CaseWorkerService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CaseWorkerServiceImpl implements CaseWorkerService {

	@Autowired
	private CaseWorkerRepository repo;

	@Override
	public CaseWorker savecaseWorker(CaseWorker caseWorker) {
		try {
			// Check if already exists
			boolean exists = repo.existsByEmailIdAndMobileNo(caseWorker.getEmailId(), caseWorker.getMobileNo());

			if (exists) {
				log.warn("Case Worker with email {} and mobile {} already exists", caseWorker.getEmailId(),
						caseWorker.getMobileNo());
				throw new IllegalArgumentException("Case Worker already exists with given Email and Mobile");
			}

			log.info("Saving Case Worker: {}", caseWorker);

			CaseWorker savedWorker = repo.save(caseWorker);

			log.info("Case Worker registered successfully with Name: {} and Status: {}", savedWorker.getName(),
					savedWorker.getActiveDeactive());

			return savedWorker;

		} catch (RuntimeException e) {
			log.error("Failed to register Case Worker. Error in Service Impl: {}", e.getMessage(), e);
			throw e; // rethrow so Controller/Resource can handle it
		}

	}

	@Override
	public CaseWorker updateCaseWorker(Long id, CaseWorker caseWorker) {
	    CaseWorker existingWorker = repo.findById(id)
	            .orElseThrow(() -> new IllegalArgumentException("Case Worker not found with ID: " + id));

	    // Update only non-null fields from request
	    if (caseWorker.getName() != null) {
	        existingWorker.setName(caseWorker.getName());
	    }
	    if (caseWorker.getEmailId() != null) {
	        existingWorker.setEmailId(caseWorker.getEmailId());
	    }
	    if (caseWorker.getMobileNo() != null) {
	        existingWorker.setMobileNo(caseWorker.getMobileNo());
	    }
	    if (caseWorker.getActiveDeactive() != null) {
	        existingWorker.setActiveDeactive(caseWorker.getActiveDeactive());
	    }

	    return repo.save(existingWorker);
	}

	@Override
	public CaseWorkerResponse softDeleteCaseWorker(Long id) {
	    CaseWorker existingWorker = repo.findById(id)
	            .orElseThrow(() -> new IllegalArgumentException("Case Worker not found with ID: " + id));

	    // Mark as Inactive (soft delete)
	    existingWorker.setActiveDeactive("Inactive");
	    log.info("Case Worker with ID {} marked as Inactive", id);
	    existingWorker.setId(id);
	    CaseWorker savedWorker = repo.save(existingWorker);

	    // Convert Entity → Response DTO
	    CaseWorkerResponse response = new CaseWorkerResponse();
	  
	   
	    response.setActiveDeactive(savedWorker.getActiveDeactive());
	    // add other fields as needed

	    return response;
	}

	@Override
	public List<CaseWorker> getActiveCaseWorkers() {
	    return repo.findByActiveDeactive("Active");
	}
}
