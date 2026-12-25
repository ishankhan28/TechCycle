package com.healthcare.dms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.techcycle.entities.DiagTest;

public interface DiagTestRepository extends JpaRepository<DiagTest,Long> {
	//long countByIdIn(Set<Long> ids);
}
