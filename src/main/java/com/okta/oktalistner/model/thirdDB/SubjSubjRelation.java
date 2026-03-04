package com.okta.oktalistner.model.thirdDB;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubjSubjRelation {

    private String subjSubjRelIdNum;
    private String subjectIdNum;
    private String childSubjIdNum;
    private String subjSubjRelCde;
    private String subjRelStrDtm;
    private String subjRelEndDtm;
    private String subjSubjRelDescTxt;
    private String subjSubjRelStsCde;
    private Integer subjSubjRelRsnCde;
    private String parSubSubRelIdNum;
    private String serviceOptCde;
    private String authLevelCde;

}
