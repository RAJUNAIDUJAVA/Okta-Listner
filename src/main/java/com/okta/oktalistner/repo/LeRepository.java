package com.okta.oktalistner.repo;

import com.ctc.wstx.util.StringUtil;
import com.okta.oktalistner.model.homeOffice.LegalEntity;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class LeRepository {
    @Autowired
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;


    public String addLE(Integer strLegEntIdSrcCde, String strLegEntTypeCde, String strTaxIdCertCde,
                        String strTaxPayerCde, String strTaxPayerIdNum) {

        String strLegalEntityId = null;

        String query = "INSERT INTO LegalEntity (LegEntIdSrcCde,LegEntTypeCde,TaxIdCertCde,TaxPayerCde,TaxPayerIdNum)" +
                " values (:legEntIdSrcCde,:legEntTypeCde,:taxIdCertCde,:taxPayerCde,:taxPayerIdNum)RETURNING LegalEntityId";


            Map<String, Object> paramMap = new HashMap<>();
            paramMap.put("legEntIdSrcCde", strLegEntIdSrcCde);
            paramMap.put("legEntTypeCde",strLegEntTypeCde );
            paramMap.put("taxIdCertCde",strTaxIdCertCde );
            paramMap.put("taxPayerCde",strTaxPayerCde );
            paramMap.put("taxPayerIdNum",strTaxPayerIdNum);

            SqlParameterSource parameterSource = new MapSqlParameterSource(paramMap);

            KeyHolder keyHolder = new GeneratedKeyHolder();

            namedParameterJdbcTemplate.update(query,parameterSource,keyHolder, new String [] {""});
            strLegalEntityId = String.valueOf(keyHolder.getKey().longValue());
            return strLegalEntityId;
    }


    public void addOrganization(String strLegalEntityId, Integer strLegEntIdSrcCde, String strOrgztnNam) {

        System.out.println("Entering addorganization method ");

        String query = "INSERT INTO Organization(LegalEntityId,LegEntIdSrcCde,OrgztnNam) values (:legalEntityId,:legEntIdSrcCde,:orgztnNam)";

        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("legalEntityId",strLegalEntityId );
        paramMap.put("legEntIdSrcCde", strLegEntIdSrcCde);
        paramMap.put("orgztnNam", strOrgztnNam);

        SqlParameterSource parameterSource = new MapSqlParameterSource(paramMap);

        namedParameterJdbcTemplate.update(query,parameterSource);
        System.out.println("Executed the query add organization table");

    }

    public void addLocation(LegalEntity legalEntity) {

        System.out.println("Enterning addLocation method");

        Integer strLocNumSrcCde = NumberUtils.createInteger(legalEntity.getLocNumSrcCde());
        String strLegalEntityId = StringUtils.trim(legalEntity.getLegalEntityId());
        String strLegEntIdSrcCde = StringUtils.trim(legalEntity.getLegEntIdSrcCde());
        String strLocatContextCde = StringUtils.trim(legalEntity.getLocatContextCde());
        String strEmailLegLocRelCde = StringUtils.trim(legalEntity.getEMailLegLocRelCde());
        String strEmailLocationTypeCde = StringUtils.trim(legalEntity.getEMailLocationTypeCde());
        String strEmailNam = StringUtils.trim(legalEntity.getEMailNam());
        if(!StringUtils.isBlank(strEmailNam)){
            strEmailNam = strEmailNam.toUpperCase();
            String strEmailLocationNum = addLocation(strEmailLocationTypeCde,strLocNumSrcCde,strLocatContextCde);
        }
    }

    private String addLocation(String strLocationTypeCde, Integer strLocNumSrcCde, String strLocatContextCde){

        String strLocationNum = null;
        System.out.println("Entering into addLocation method 2");
        String query = "INSERT INTO Location (LocNumSrcCde, LocationTypeCde, LocationContextCde) " +
                "values (:locNumSrcCde, :locationTypeCde, :locationContextCde) RETRUNING StrLocationNum";

        Map<String ,Object > params = new HashMap<>();
        params.put("locNumSrcCde", strLocNumSrcCde);
        params.put("locationTypeCde", strLocationTypeCde);
        params.put("locationContextCde",strLocatContextCde );

        SqlParameterSource parameterSource = new MapSqlParameterSource(params);

        KeyHolder keyHolder = new GeneratedKeyHolder();

        namedParameterJdbcTemplate.update(query, parameterSource,keyHolder, new String[] {"StrLocationNum"});
        strLocationNum = String.valueOf(keyHolder.getKey().longValue());
        return strLocationNum;
    }
}

