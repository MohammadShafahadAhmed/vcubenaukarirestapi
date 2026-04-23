package com.vcube.vcubenaukariportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.vcubenaukariportal.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
