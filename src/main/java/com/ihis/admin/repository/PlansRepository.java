package com.ihis.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ihis.admin.entity.Plans;

@Repository
public interface PlansRepository extends JpaRepository<Plans, Integer>{

	boolean existsByPlanName(String name);
	boolean existsById(Integer id);
	List<Plans> findByActiveDeactiveIgnoreCase(String string);
}
