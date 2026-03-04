package com.okta.oktalistner.service;

import com.okta.oktalistner.model.CreateAccountReply;
import com.okta.oktalistner.model.CreateAccountRequest;
import com.okta.oktalistner.model.firstDB.Subject;
import com.okta.oktalistner.model.homeOffice.LegalEntity;
import com.okta.oktalistner.model.homeOffice.Telephone;
import com.okta.oktalistner.model.oktaResponse.OktaUserResponse;
import com.okta.oktalistner.model.secondDb.SignOnAccount;
import com.okta.oktalistner.model.thirdDB.SubjSubjRelation;
import com.okta.oktalistner.repo.RelationshipRepository;
import com.okta.oktalistner.repo.SubjectRepository;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class TranscationCoordinatorService {
    @Autowired
    RelationshipRepository relationshipRepository;
    @Autowired
    LeService leservice;
    @Autowired
    SubjectRepository subjectRepository;
    @Autowired
    OperationAccessService operationAccessService;
    @Autowired
    OktaAccessService oktaAccessService;

    public CreateAccountReply createAccount(CreateAccountRequest request) {

        CreateAccountReply createAccountReply = null;

        boolean isLdapSuccess = false;
        String operatorNum= null;

        try{
            createAccountReply = new CreateAccountReply();


            String enrollLoginId = StringUtils.trim(request.getEnroollLoginId());
            String enrollOrgTypeCde = StringUtils.trim(request.getEnrollOrgTypeCode());

            String taxpayerCde = StringUtils.trim(request.getTaxPayerCde());
            String taxPayerIdnum = StringUtils.trim(request.getTaxPayerIdNum());
            String orgztnum = StringUtils.trim(request.getOrgztNam());
            String orgTelephoneAreaCde = StringUtils.trim(request.getOrgTelephoneAreaCde());
            String orgTelephoneCntrlNum = StringUtils.trim(request.getOrgTelephoneCntNum());
            String orgTelephoneExtNum = StringUtils.trim(request.getOrgTelephoneExtNum());
            String orgTelephoneUnqNum = StringUtils.trim(request.getOrgTelephoneUnqNum());
            String orgAltFormatTelNum = StringUtils.trim(request.getOrgAltFormatTelNum());
            String domesticAddressInd= StringUtils.trim(request.getDomesticAddressInd());
            String addressLine1Txt = StringUtils.trim(request.getAddressLine1Txt());
            String addressLine2Txt = StringUtils.trim(request.getAddressLine2Txt());
            String cityLongNam = StringUtils.trim(request.getCityLongNam());
            String countryCde = StringUtils.trim(request.getCountryCde());
            String foreignPostalTxt = StringUtils.trim(request.getForeignPostalTxt());
            String stateProvCde = StringUtils.trim(request.getStateProvCde());
            String streetAdrTxt = StringUtils.trim(request.getStreetAdrTxt());
            String zipCde = StringUtils.trim(request.getZipCde());


            // Contact Details
            String lineageTitleCde = StringUtils.trim(request.getLineageTitleCde());
            String personalFirstNam = StringUtils.trim(request.getPersonFirstName());
            String personLastNam = StringUtils.trim(request.getPersonLastNam());
            String personMiddleNam = StringUtils.trim(request.getPersonMiddleNam());
            String saluationTxt = StringUtils.trim(request.getSaluationTxt());
            String profDesgnTxt = StringUtils.trim(request.getProfDesgTxt());
            String contactTelephoneAreaCde = StringUtils.trim(request.getContactTelephoneAreaCde());
            String contactTelephoneCntlNum = StringUtils.trim(request.getContactTelephoneCntlNum());
            String contactTelephoneExtNum = StringUtils.trim(request.getContactTelephoneExtNum());
            String contactTelephoneUnqNum = StringUtils.trim(request.getContactTelephoneUnqNum());
            String emailNam = StringUtils.trim(request.getEmailNam());

            // general Detais

            operatorNum = StringUtils.trim(request.getOperatorNum());
            String logonCredQuesTxt = StringUtils.trim(request.getLogonCredQuesTxt());
            String logonCredAnsTxt = StringUtils.trim(request.getLogonCredAnsTxt());
            String specialHandleTxt = StringUtils.trim(request.getSpecialHandlTxt());
            String signOnAcctDescTxt = StringUtils.trim(request.getSignOnAcctDesctxt());
            String password = StringUtils.trim(request.getPassword());
            String subRelStrDtm = request.getSubRelStrDtm();

            Subject subject = new Subject(null,"34", null,"30",null, null);

            String subjectIdNum= relationshipRepository.createSubject(subject);

            SignOnAccount signOnAccount = new SignOnAccount();
            signOnAccount.setSubjectIdNum(subjectIdNum); // primary key of the createSubject call;
            signOnAccount.setOperatornum(operatorNum); // setting operator num as nulll
            signOnAccount.setStatuscode("A"); // setting SIGNON_ACCT_STATUS_CDE_FORA_ACTIVE setting act status as active
            signOnAccount.setLogonCredQuesTxt(logonCredQuesTxt);// which received from the input
            signOnAccount.setLogonCredAnsTxt(logonCredAnsTxt);// which received from the input
            signOnAccount.setDescText(signOnAcctDescTxt);// which received from input
            signOnAccount.setSpecialHandleText(specialHandleTxt); // which received from input
            signOnAccount.setAccountCrtUserTypeCde(enrollOrgTypeCde);
            String signOnAccountNum = leservice.createSignOnAccount(signOnAccount);
            if(enrollOrgTypeCde.equals("C")){
                List<SignOnAccount> signOnAccountList = subjectRepository.getSAForStatOperNum(enrollLoginId,"A");
                if(CollectionUtils.isEmpty(signOnAccountList)){
                    System.out.println("No data found for C and no signOnAccountData");
                }
                else{
                    signOnAccount = signOnAccountList.get(0);
                }

                String strOperSubjectIdNum = signOnAccount.getSubjectIdNum();
                SubjSubjRelation subjSubjRelation = new SubjSubjRelation();
                subjSubjRelation.setSubjectIdNum(strOperSubjectIdNum); // first DB call primary num
                subjSubjRelation.setChildSubjIdNum(subjectIdNum); // firsr DB call primary num
                subjSubjRelation.setSubjSubjRelCde("21");// setting 21 as relation code
                subjSubjRelation.setSubjRelStrDtm(subRelStrDtm);// which received from request
                subjSubjRelation.setSubjSubjRelStsCde("A");
                subjSubjRelation.setSubjSubjRelRsnCde(null);

                String strSubjSubjRelIdNum = operationAccessService.createSubjSubjRelation(subjSubjRelation);

                OktaUserResponse userResponse = oktaAccessService.getAccount(enrollLoginId);
                orgztnum = StringUtils.trim(userResponse.getOrg());

                System.out.println("organization name from C  is"+orgztnum);
            }

            String strOrgLegalEntityId = null;
            String strContactLegalEntityId = null;

            if(enrollOrgTypeCde.equals("H")){
                LegalEntity legalEntityForOrg = new LegalEntity();
                legalEntityForOrg.setLegEntIdSrcCde("30");
                legalEntityForOrg.setLegEntTypeCde("01");
                legalEntityForOrg.setServiceProviderType("0");
                legalEntityForOrg.setTaxIdCertCde("N");


                if(!taxpayerCde.isEmpty() && !taxPayerIdnum.isEmpty()){
                    legalEntityForOrg.setTaxPayerCde(taxpayerCde);
                    legalEntityForOrg.setTaxPayerIdNum(taxPayerIdnum);
                }
                else{
                    legalEntityForOrg.setTaxIdCertCde(null);
                    legalEntityForOrg.setTaxPayerIdNum(null);
                }

                legalEntityForOrg.setOrgztnNam(orgztnum);
                legalEntityForOrg.setLocNumSrcCde("30");
                legalEntityForOrg.setLocatContextCde("2");
                legalEntityForOrg.setTelephoneArrayCnt("1");

                Telephone telephone = new Telephone();
                telephone.setTelLegLocalRelCde("2");
                telephone.setTelLocationTypeCde("5");
                telephone.setTelephoneAreaCde(orgTelephoneAreaCde);
                telephone.setTelephoneCntlNum(orgTelephoneCntrlNum);
                telephone.setTelephoneExtNum(orgTelephoneExtNum);
                telephone.setTelephoneExtNum(orgTelephoneExtNum);
                telephone.setAltFormatTelNum(orgAltFormatTelNum);
                telephone.setTelUsageTypeCde("01");

                List<Telephone> telephoneList = new ArrayList<>();
                telephoneList.add(telephone);

                legalEntityForOrg.setTelephone(telephoneList);

                legalEntityForOrg.setAddressLegLocRelCde("1");
                legalEntityForOrg.setAddressLocationTypeCde("2");
                legalEntityForOrg.setAddressLine1Txt(addressLine1Txt);
                legalEntityForOrg.setAddressLine2Txt(addressLine2Txt);
                legalEntityForOrg.setCityLongNam(cityLongNam);
                legalEntityForOrg.setStateProvCde(stateProvCde);
                legalEntityForOrg.setStreetAdrTxt(streetAdrTxt);
                legalEntityForOrg.setCountryCde(countryCde);
                legalEntityForOrg.setForeignPostalTxt(foreignPostalTxt);

                if(domesticAddressInd.equalsIgnoreCase("TRUE")){
                    legalEntityForOrg.setZipCde(zipCde);
                    if(cityLongNam.length() > 14){
                        legalEntityForOrg.setCityNam(cityLongNam.substring(0,14));
                    }
                    else{
                        legalEntityForOrg.setCityNam(cityLongNam);
                    }
                }
                else{
                    legalEntityForOrg.setCityNam("");
                    legalEntityForOrg.setZipCde("99999");
                }

                legalEntityForOrg.setAddressTypeCde("3");
                strOrgLegalEntityId = leservice.addOrg(legalEntityForOrg);
                System.out.println("legal entity table created from home user with "+strOrgLegalEntityId);


                // pop



            }
        }

        catch (Exception e){
            throw e;
        }
        return  createAccountReply;
    }
}
