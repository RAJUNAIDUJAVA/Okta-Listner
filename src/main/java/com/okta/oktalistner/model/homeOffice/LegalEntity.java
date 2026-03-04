package com.okta.oktalistner.model.homeOffice;

import lombok.Data;

import java.util.List;
@Data
public class LegalEntity {

    private String legalEntityId;
    private String legEntIdSrcCde;
    private String legEntTypeCde;
    private String serviceProviderType;
    private String taxIdCertCde;
    private String taxPayerCde;
    private String taxPayerIdNum;
    private String legEntRelCde;
    private String altLegalEntityId;
    private String altLegEntTypeCde;
    private String altIdSourceCde;
    private String orgztnNam;
    private String nameTypeCde;
    private String nameChangeDte;
    private String lineageTitleCde;
    private String personFirstNam;
    private String personLastNam;
    private String personMiddleNam;
    private String saluationTxt;
    private String personalNam;
    private String locNumSrcCde;
    private String locatContextCde;
    private String profDesignationArrayCnt;
    private List<ProfDesignation> profDesignation;
    private String telephoneArrayCnt;
    private List<Telephone> telephone;
    private String eMailLocationNum;
    private String eMailLegLocRelCde;
    private String eMailLocationTypeCde;
    private String eMailNam;
    private String addressLocationNum;
    private String addressLegLocRelCde;
    private String addressLocationTypeCde;
    private String addressLine1Txt;
    private String addressLine2Txt;
    private String apartmentTxt;
    private String buildingNam;
    private String cityNam;
    private String countryCde;
    private String foreignPostalTxt;
    private String foreignZipCde;
    private String indivLocationTxt;
    private String stateProvCde;
    private String streetAdrTxt;
    private String zipCde;
    private String cityLongNam;
    private String addressTypeCde;
}
