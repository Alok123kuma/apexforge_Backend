package com.apexforge.apexforgeBackend.repository;

import com.apexforge.apexforgeBackend.model.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubmissionRepository extends JpaRepository<UserDetails, Long> {
}