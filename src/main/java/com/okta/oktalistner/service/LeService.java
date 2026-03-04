package com.okta.oktalistner.service;

import com.okta.oktalistner.model.homeOffice.LegalEntity;
import com.okta.oktalistner.model.secondDb.SignOnAccount;
import com.okta.oktalistner.repo.LeRepository;
import com.okta.oktalistner.repo.SubjectRepository;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LeService {
    @Autowired
    SubjectRepository subjectRepository;
    @Autowired
    LeRepository leRepository;

    public String createSignOnAccount(SignOnAccount signOnAccount){
        String strSubjectIdNum = StringUtils.trim(signOnAccount.getSubjectIdNum());
        String strOperatorNum = StringUtils.trim(signOnAccount.getOperatornum());
        String strEntprsSecurityNum = StringUtils.trim(signOnAccount.getEntrprsSecurityNum());
        String strSignonAcctStsCde = StringUtils.trim(signOnAccount.getStatuscode());
        String strLogonCredQuestTxt = StringUtils.trim(signOnAccount.getLogonCredQuesTxt());
        String strLogonCredAnsTxt = StringUtils.trim(signOnAccount.getLogonCredAnsTxt());
        String strSignonAcctDescTxt = StringUtils.trim(signOnAccount.getDescText());
        String strSpecialHandlTxt = StringUtils.trim(signOnAccount.getSpecialHandleText());
        String strAcctCrtUserTypeCde = StringUtils.trim(signOnAccount.getAccountCrtUserTypeCde());

        String signOnAccountNum = subjectRepository.addSignOnAccount(strSubjectIdNum,strOperatorNum,strEntprsSecurityNum,
                strSignonAcctStsCde, strLogonCredQuestTxt, strLogonCredAnsTxt, strSignonAcctDescTxt,
                strSpecialHandlTxt, strAcctCrtUserTypeCde);

        return signOnAccountNum;
    }

    public String addOrg(LegalEntity legalEntity) {

        System.out.println("Entering into addorg method");
        String strLegalEntityId = null;

        Integer strLegEntIdSrcCde = NumberUtils.createInteger(legalEntity.getLegEntIdSrcCde());
        String strLegEntTypeCde = StringUtils.trim(legalEntity.getLegEntTypeCde());
        String strTaxIdCertCde = StringUtils.trim(legalEntity.getTaxIdCertCde());
        String strTaxPayerCde = StringUtils.trim(legalEntity.getTaxPayerCde());
        String strTaxPayerIdNum = StringUtils.trim(legalEntity.getTaxPayerIdNum());
        strLegalEntityId = leRepository.addLE(strLegEntIdSrcCde,strLegEntTypeCde,strTaxIdCertCde,
                strTaxPayerCde,strTaxPayerIdNum);

        System.out.println("Completed addLE method");

        String strOrgztnNam = StringUtils.trim(legalEntity.getOrgztnNam());

        leRepository.addOrganization(strLegalEntityId,strLegEntIdSrcCde,strOrgztnNam); // based on legalENtity db call output we are legalEntityID
        legalEntity.setLegalEntityId(strLegalEntityId);
        leRepository.addLocation(legalEntity);
        return strLegalEntityId;

    }
}
