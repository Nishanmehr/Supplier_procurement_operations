package com.project.spo.transformer;


import com.project.spo.dtos.requests.ProcurementCompanyRegistrationDto;
import com.project.spo.enums.CompanyStatus;
import com.project.spo.model.ProcurementCompany;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class CompanyAdopter {

    public ProcurementCompany mapToProcurementCompanyDto(
            ProcurementCompanyRegistrationDto dto){
        return ProcurementCompany.builder()
                // Company Fields
                .legalName(dto.getLegalName())
                .displayName(dto.getDisplayName())
                .companyType(dto.getCompanyType())
                .companyStatus(CompanyStatus.DRAFT)
                .taxId(dto.getTaxId())
                .taxRegNumber(dto.getTaxRegNumber())
                .govtRegNumber(dto.getGovtRegNumber())
                .contactName(dto.getPrimaryContactNumber())
                .contactName(dto.getContactName())
                .contactEmail(dto.getContactEmail())
                .addressLine1(dto.getAddressLine1())
                .addressLine2(dto.getAddressLine2())
                .addressLine3(dto.getAddressLine3())
                .city(dto.getCity())
                .country(dto.getCountry())
                //Procurement Fields
                .baseCurrency(dto.getBaseCurrency())
                .annualProcurementBudget(dto.getAnnualProcurementBudget())
                .availableBudget(dto.getAvailableBudget())
                .approvalRequired(dto.getApprovalRequired())
                .approvalLevels(dto.getApprovalLevels())
                .autoApprovalThreshold(dto.getAutoApprovalThreshold())
                .rfqRequiredThreshold(dto.getRfqRequiredThreshold())
                .rfpRequiredThreshold(dto.getRfpRequiredThreshold())
                .contractRequired(dto.getContractRequired())
                .erpSystem(dto.getErpSystem())
                .erpCompanyCode(dto.getErpCompanyCode())
                .costCenterPrefix(dto.getCostCenterPrefix())
                // Default Values
                .activeSuppliers(0)
                .activeContracts(0)
                .activePurchaseOrders(0)
                .activePurchaseRequests(0)
                .complianceReviewRequired(true)
                .legalReviewRequired(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .createdBy(dto.getContactName())
                .updatedBy(dto.getContactEmail())
                .build();

    }

}
