package com.okta.oktalistner.repo;

import com.okta.oktalistner.mapper.SignOnAccountRowMapper;
import com.okta.oktalistner.model.secondDb.SignOnAccount;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Repository
public class SubjectRepository {

    @Autowired
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    public String addSignOnAccount(String SubjectIdNum, String OperatorNum, String EntprsSecurityNum,
                                   String SignonAcctStsCde, String LogonCredQuestTxt, String LogonCredAnsTxt,
                                   String SignonAcctDescTxt, String SpecialHandlTxt, String AcctCrtUserTypeCde) {
        String signOnAccountNum = null;
        String query = "INSERT INTO SignOnAccount (SubjectIdNum, OperatorNum, EntprsSecurityNums, SignonAcctStsCde," +
                " LogonCredQuestTxt, LogonCredAnsTxt, SignonAcctDescTxt,  SpecialHandlTxt, AcctCrtUserTypeCde ) " +
                "values (:subjectIdNum, :operatorNum, :entprsSecurityNum, :signonAcctStsCde, " +
                ":logonCredQuestTxt, :logonCredAnsTxt, :signonAcctDescTxt, :specialHandlTxt, :acctCrtUserTypeCde) RETURNING addsignonaccountkey";
        Map<String, Object> params = new HashMap<>();
        params.put("subjectIdNum", Integer.valueOf(SubjectIdNum));
        params.put("operatorNum", OperatorNum);
        params.put("entprsSecurityNum", EntprsSecurityNum);
        params.put("signonAcctStsCde", SignonAcctStsCde);
        params.put("logonCredQuestTxt", LogonCredQuestTxt);
        params.put("logonCredAnsTxt",LogonCredAnsTxt);
        params.put("signonAcctDescTxt", SignonAcctDescTxt);
        params.put("specialHandlTxt",SpecialHandlTxt );
        params.put("acctCrtUserTypeCde", AcctCrtUserTypeCde);
       Integer id = namedParameterJdbcTemplate.queryForObject(query,params, Integer.class);
        signOnAccountNum = String.valueOf(id);
        System.out.println(signOnAccountNum);
        return signOnAccountNum;
    }

    private String getIdentity() {
        String strIdentity = null;
        String query = "SELECT currval('sequence_name')";
        strIdentity = namedParameterJdbcTemplate.getJdbcTemplate().queryForObject(query,String.class);
        return strIdentity;
    }

    public List<SignOnAccount> getSAForStatOperNum(String enrollLoginId, String signonAcctStsCde) {

        List<SignOnAccount> signOnAccountList = null;

        String query = "SELECT  Addsignonaccountkey, SubjectIdNum, OperatorNum, EntprsSecurityNums,SignonAcctStsCde, LogonCredQuestTxt," +
                "LogonCredAnsTxt,SignonAcctDescTxt,SpecialHandlTxt,AcctCrtUserTypeCde " +
                "FROM SignOnAccount WHERE Lower(OperatorNum) LIKE Lower(:operatorNum) AND SignonAcctStsCde = :signonAcctStsCde";

        Map<String , Object> paramMap = new HashMap<>();
        paramMap.put("operatorNum",enrollLoginId);
        paramMap.put("signonAcctStsCde", signonAcctStsCde);
        SqlParameterSource parameterSource = new MapSqlParameterSource(paramMap);
        RowMapper<SignOnAccount> signOnAccountRowMapper = new SignOnAccountRowMapper();
        signOnAccountList = namedParameterJdbcTemplate.query(query,parameterSource,signOnAccountRowMapper);
        return signOnAccountList;

    }

    public String addSubjectSubjectRel(String strSubjectIdNum, String strChildSubjIdNum, String strSubjSujRelCde,
                                       Date dteSubJRelStrDtm, Date dteSubjRelEndDtm, String strSubjSubjRelDescTxt,
                                       String strSubjSubjRelStsCde, Integer strSubjSubjRelRsnCde, BigDecimal strParSubSubRelIdNum) {

        String strSubjSubjRelIdNum = null;

        String query = "INSERT INTO SubjectSubjectRel (SubjectIdNum, ChildSubjIdNum,SubjSubjRelCde,SubjRelStrDtm," +
                "SubjRelEndDtm,SubjSubjRelDescTxt,SubjSubjRelStsCde,SubjSubjRelRsnCde,ParSubSubRelIdNum) values (:subjectIdNum," +
                ":childSubjIdNum,:subjSujRelCde, :subJRelStrDtm, :subjRelEndDtm, :subjSubjRelDescTxt," +
                ":subjSubjRelStsCde, :subjSubjRelRsnCde, :parSubSubRelIdNum) RETURNING SubjSubjRelIdNum";
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("subjectIdNum", strSubjectIdNum);
        paramMap.put("childSubjIdNum", strChildSubjIdNum);
        paramMap.put("subjSujRelCde", strSubjSujRelCde);
        paramMap.put("subJRelStrDtm", dteSubJRelStrDtm);
        paramMap.put("subjRelEndDtm", dteSubjRelEndDtm);
        paramMap.put("subjSubjRelDescTxt", strSubjSubjRelDescTxt);
        paramMap.put("subjSubjRelStsCde", strSubjSubjRelStsCde);
        paramMap.put("subjSubjRelRsnCde", strSubjSubjRelRsnCde);
        paramMap.put("parSubSubRelIdNum",strParSubSubRelIdNum);

        SqlParameterSource parameterSource = new MapSqlParameterSource(paramMap);
        KeyHolder keyHolder = new GeneratedKeyHolder();
        Integer key=namedParameterJdbcTemplate.update(query,parameterSource,keyHolder,new String []{"SubjSubjRelIdNum"});

        strSubjSubjRelIdNum = String.valueOf(keyHolder.getKey().longValue());

        System.out.println("keyy of the subSubjRelIdNum is"+ strSubjSubjRelIdNum);

        return strSubjSubjRelIdNum;
    }
}
