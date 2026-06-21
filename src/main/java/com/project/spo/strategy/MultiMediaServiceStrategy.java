package com.project.spo.strategy;

import com.project.spo.constaints.SystemConstant;
import com.project.spo.services.AwsService;
import com.project.spo.services.AzureService;
import com.project.spo.services.ImageKitService;
import com.project.spo.services.MultiMediaService;
import org.springframework.stereotype.Component;

@Component
public class MultiMediaServiceStrategy {
    private AwsService awsService;
    private AzureService azureService;
    private ImageKitService imageKitService;

    public MultiMediaServiceStrategy(AzureService azureService,
                                     AwsService awsService,
                                     ImageKitService imageKitService){
        this.imageKitService=imageKitService;
        this.azureService=azureService;
        this.awsService = awsService;
    }

    public MultiMediaService service(String claudServiceName){
        switch (claudServiceName){
            case SystemConstant.AWS_SERVICE_NAME:
                return awsService;
            case SystemConstant.AZURE_SEVICE_NAME:
                return azureService;
            case SystemConstant.IMAGEKIT_SERVICE_NAME:
                return imageKitService;
            default:
                throw new IllegalArgumentException("Incorrect Service Name passed");
        }
    }
}
