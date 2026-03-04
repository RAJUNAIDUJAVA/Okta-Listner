package com.okta.oktalistner.service;

import com.okta.oktalistner.model.thirdDB.SubjSubjRelation;
import com.okta.oktalistner.repo.SubjectRepository;
import com.okta.oktalistner.utility.FormatHelper;
import io.micrometer.common.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Date;

@Service
public class OperationAccessService {
    @Autowired
    SubjectRepository subjectRepository;


    public String createSubjSubjRelation(SubjSubjRelation subjSubjRelation) {

        String strSubjSubjRelIdNum;
        String strSubjectIdNum = null;
        String strChildSubjIdNum = null;
        String strSubjSujRelCde = null;
        String strSubjSubjRelDescTxt = null;
        String strSubjSubjRelStsCde = null;
        BigDecimal strParSubSubRelIdNum = null;
        String strServiceOptCde = null;
        String strAuthLevelCde = null;

        if(StringUtils.isNotBlank(subjSubjRelation.getSubjectIdNum())){
            strSubjectIdNum = subjSubjRelation.getSubjectIdNum();
        }

        if(StringUtils.isNotBlank(subjSubjRelation.getChildSubjIdNum())){
            strChildSubjIdNum= subjSubjRelation.getChildSubjIdNum();
        }
        if(StringUtils.isNotBlank(subjSubjRelation.getSubjSubjRelCde())){
            strSubjSujRelCde = subjSubjRelation.getSubjSubjRelCde();
        }

        Date dteSubJRelStrDtm = FormatHelper.toJavaDate(subjSubjRelation.getSubjRelStrDtm());
        Date dteSubjRelEndDtm = FormatHelper.toJavaDate(subjSubjRelation.getSubjRelEndDtm());


        if(StringUtils.isNotBlank(subjSubjRelation.getSubjSubjRelDescTxt())){
            strSubjSubjRelDescTxt = subjSubjRelation.getSubjSubjRelDescTxt();
        }

        if(StringUtils.isNotBlank(subjSubjRelation.getSubjSubjRelStsCde())){
            strSubjSubjRelStsCde = subjSubjRelation.getSubjSubjRelStsCde();
        }

        Integer strSubjSubjRelRsnCde = subjSubjRelation.getSubjSubjRelRsnCde();

        if(StringUtils.isNotBlank(subjSubjRelation.getParSubSubRelIdNum())){
            strParSubSubRelIdNum = new BigDecimal(subjSubjRelation.getParSubSubRelIdNum());
        }

        if(StringUtils.isNotBlank(subjSubjRelation.getServiceOptCde())){
            strServiceOptCde = subjSubjRelation.getServiceOptCde();
        }
        if(StringUtils.isNotBlank(subjSubjRelation.getAuthLevelCde())){
            strAuthLevelCde = subjSubjRelation.getAuthLevelCde();
        }

        strSubjSubjRelIdNum= subjectRepository.addSubjectSubjectRel(strSubjectIdNum, strChildSubjIdNum, strSubjSujRelCde
        ,dteSubJRelStrDtm,dteSubjRelEndDtm,strSubjSubjRelDescTxt, strSubjSubjRelStsCde,strSubjSubjRelRsnCde,strParSubSubRelIdNum);
        return strSubjSubjRelIdNum;
    }
}
