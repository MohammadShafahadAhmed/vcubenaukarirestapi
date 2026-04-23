 package com.vcube.vcubenaukariportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.vcubenaukariportal.model.Application;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
	boolean existsByUserIdAndJobId(Long userId,Long JobId);

}
