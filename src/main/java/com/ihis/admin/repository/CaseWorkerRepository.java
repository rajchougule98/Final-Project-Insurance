package com.ihis.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.ihis.admin.entity.CaseWorker;

@Repository
public interface CaseWorkerRepository extends JpaRepository<CaseWorker, Long> {

	boolean existsByEmailIdAndMobileNo(String emailId,String mobile);

	List<CaseWorker> findByActiveDeactive(String string);
	
}
