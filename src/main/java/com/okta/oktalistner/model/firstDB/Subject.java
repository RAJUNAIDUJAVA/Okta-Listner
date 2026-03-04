package com.okta.oktalistner.model.firstDB;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Subject {
    private String subjectIdnum;
    private String subjectTypeCde;
    private String subjectNum;
    private String subjNumSrcCde;
    private String roleTypeCde;
    private String serviceFeePct;
}
