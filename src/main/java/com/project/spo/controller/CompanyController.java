package com.project.spo.controller;


import com.project.spo.dtos.requests.ProcurementCompanyRegistrationDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

import java.awt.*;

@Slf4j
@RestController
@RequestMapping("api/v1/company")
public class CompanyController {
    @PostMapping("/procurement-company/register", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity registrationCompany(
            @RequestPart String procurementCompanyDetails,
            @RequestPart MultipartFile companyLogo,
            @RequestPart MultipartFile companyRegCertificate){

        // String JSON Mapped to -> ProcurementCompanyRegistrationDto
        ObjectMapper objectMapper = new ObjectMapper();
        ProcurementCompanyRegistrationDto procurementCompanyRegistrationDto
                = objectMapper.readValue(procurementCompanyDetails,ProcurementCompanyRegistrationDto.class)
// ProcurementCompanyServicce -> all the business logic going to happen here
    }


}
