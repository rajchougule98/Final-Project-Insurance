package com.ihis.admin.service;

import java.util.List;

import com.ihis.admin.dto.CaseWorkerRequest;
import com.ihis.admin.dto.CaseWorkerResponse;
import com.ihis.admin.entity.CaseWorker;

public interface CaseWorkerService {

	



	CaseWorker savecaseWorker(CaseWorker caseWorker);

	CaseWorker updateCaseWorker(Long id, CaseWorker workerEntity);

	CaseWorkerResponse softDeleteCaseWorker(Long id);

	List<CaseWorker> getActiveCaseWorkers();

	

}
