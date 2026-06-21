package com.project.spo.services;


import com.project.spo.constaints.SystemConstant;
import com.project.spo.dtos.requests.ProcurementCompanyRegistrationDto;
import com.project.spo.model.ProcurementCompany;
import com.project.spo.repository.ProcurementCompanyRepository;
import com.project.spo.strategy.MultiMediaServiceStrategy;
import com.project.spo.transformer.CompanyAdopter;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.util.http.parser.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@Slf4j
public class ProcurementCompanyService {

    private CompanyAdopter companyAdopter;
    private ProcurementCompanyRepository procurementCompanyRepository;
    private MultiMediaServiceStrategy multiMediaServiceStrategy;

    @Autowired
    public ProcurementCompanyService(CompanyAdopter companyAdopter,
                                     ProcurementCompanyRepository procurementCompanyRepository,
                                     MultiMediaServiceStrategy multiMediaServiceStrategy){
                this.companyAdopter = companyAdopter;
                this.procurementCompanyRepository = procurementCompanyRepository;
                this.multiMediaServiceStrategy=multiMediaServiceStrategy;
            }

    public ProcurementCompany registerProcurementCompany(
            ProcurementCompanyRegistrationDto procurementCompanyRegistrationDto,
            MultipartFile companyRegCertificate,
            MultipartFile companyLogo){

        // map the dto to the procurement company object
        ProcurementCompany procurementCompany = companyAdopter.mapToProcurementCompanyDto
                (procurementCompanyRegistrationDto);
        // call the repository layer and save it.
      procurementCompany =  procurementCompanyRepository.save(procurementCompany);
      // imagekit upload document flow
        MultiMediaService multiMediaService = multiMediaServiceStrategy.service(SystemConstant.IMAGEKIT_SERVICE_NAME);
        multiMediaService.getImage();
    }

}
