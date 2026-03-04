package com.okta.oktalistner.mapper;

import com.okta.oktalistner.model.secondDb.SignOnAccount;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class SignOnAccountRowMapper implements RowMapper<SignOnAccount> {

    @Override
    public SignOnAccount mapRow(ResultSet rs, int rowNum) throws SQLException {
        SignOnAccount signOnAccount = new SignOnAccount();
        signOnAccount.setAccountCrtUserTypeCde(rs.getString("AcctCrtUserTypeCde"));
        signOnAccount.setStatuscode(rs.getString("SignOnAcctStsCde"));
        signOnAccount.setOperatornum(rs.getString("OperatorNum"));
        signOnAccount.setSubjectIdNum(rs.getString("SubjectIdNum"));
        signOnAccount.setSpecialHandleText(rs.getString("SpecialHandlTxt"));
        signOnAccount.setDescText(rs.getString("SignonAcctDescTxt"));
        signOnAccount.setEntrprsSecurityNum(rs.getString("EntprsSecurityNums"));
        signOnAccount.setLogonCredAnsTxt(rs.getString("LogonCredAnsTxt"));
        signOnAccount.setLogonCredQuesTxt(rs.getString("LogonCredQuestTxt"));
        signOnAccount.setSignOnAccountNum(rs.getString("Addsignonaccountkey"));
        return signOnAccount;
    }
}
