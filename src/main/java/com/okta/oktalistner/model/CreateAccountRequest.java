package com.okta.oktalistner.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateAccountRequest {
    private String enroollLoginId;
    private String enrollOrgTypeCode;
    private String enrollAuthLevelCde;
    private String orgLegalEntityIdNum;
    private String taxPayerCde;
    private String taxPayerIdNum;
    private String orgztNam;
    private String orgTelephoneAreaCde;
    private String orgTelephoneCntNum;
    private String orgTelephoneExtNum;
    private String orgTelephoneUnqNum;
    private String orgAltFormatTelNum;
    private String domesticAddressInd;
    private String addressLine1Txt;
    private String addressLine2Txt;
    private String cityLongNam;
    private String countryCde;
    private String foreignPostalTxt;
    private String stateProvCde;
    private String streetAdrTxt;
    private String zipCde;
    private String contactLegalEntityIdNum;
    private String lineageTitleCde;
    private String personLastNam;
    private String personMiddleNam;
    private String saluationTxt;
    private String  profDesgTxt;
    private String contactTelephoneAreaCde;
    private String contactTelephoneCntlNum;
    private String contactTelephoneUnqNum;
    private String emailNam;
    private String operatorNum;
    private String logonCredQuesTxt;
    private String logonCredAnsTxt;
    private String specialHandlTxt;
    private String password;
    private String subRelStrDtm;
    private String personFirstName;
    private String contactTelephoneExtNum;
    private String signOnAcctDesctxt;
}
