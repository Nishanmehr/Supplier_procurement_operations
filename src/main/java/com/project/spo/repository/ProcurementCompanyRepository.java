package com.project.spo.repository;

import com.project.spo.model.ProcurementCompany;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ProcurementCompanyRepository extends JpaRepository<ProcurementCompany, UUID> {
}
