package com.project.spo.model;


import com.project.spo.enums.EmploymentType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "employees")
public class Employee extends User{

    @Column(unique = true, nullable = false)
    private String employeeId;

    private String designation;

    private String department;

    private String costCenter;

    private String businessUnit;


    @Enumerated
    private EmploymentType employmentType;

    @ManyToOne
    private Employee manager;

    private BigDecimal approvalLimit;

    private Boolean procurementApprover;

    private Boolean financeApprover;
}
