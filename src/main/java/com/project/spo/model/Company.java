package com.project.spo.model;

import com.project.spo.enums.CompanyStatus;
import com.project.spo.enums.CompanyType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;


@Inheritance(strategy = InheritanceType.JOINED)
@SuperBuilder
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name ="companies")
public class Company extends GlobalRecord{

    private String legalName;
    private String displayName;
    private String companyID;
    @Enumerated
    private CompanyType companyType;
    @Enumerated
    private CompanyStatus companyStatus;
    private String mainLogoUrl;
    private String taxId;
    private String taxRegNumber;
    private String govtRegNumber;
    private String contactName;
    private String contactEmail;
    private String addressLine1;
    private String addressLine2;
    private String addressLine3;
    private String city;
    private String country;

    @OneToMany
    private List<Activity> activities;
    @OneToMany
    private List<Attachment> attachments;
}
