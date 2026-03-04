package com.okta.oktalistner.model.secondDb;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class SignOnAccount {

    private String signOnAccountNum;
    private String entrprsSecurityNum;
    private String logonCredQuesTxt;
    private String logonCredAnsTxt;
    private String subjectIdNum;
    private String accountCrtUserTypeCde;
    private String operatornum;
    private String statuscode;
    private String descText;
    private String specialHandleText;
}
