package com.okta.oktalistner.repo;

import com.okta.oktalistner.model.firstDB.Subject;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.relational.core.sql.In;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Types;
import java.util.HashMap;
import java.util.Map;

@Repository
public class RelationshipRepository {

    @Autowired
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public String createSubject(Subject subject){

        String subjectIdNum = null;

        String query = "insert into subject (subjecttypecde, subjectNum, subjnumsrccde) values(:subjectTypeCde,:subjectNum,:subjNumSrcCde)";
        Integer subjectTypeCde= Integer.valueOf(StringUtils.trim(subject.getSubjectTypeCde()));
        String subjectNum = StringUtils.trim(subject.getSubjectNum());
        Integer subjNumSrcCde = Integer.valueOf(StringUtils.trim(subject.getSubjNumSrcCde()));
        SqlParameterSource params = new MapSqlParameterSource()
                .addValue("subjectTypeCde",subjectTypeCde)
                .addValue("subjectNum", subjectNum)
                .addValue("subjNumSrcCde", subjNumSrcCde);
        KeyHolder keyHolder = new GeneratedKeyHolder();
        // when we are setting parameters to the variables we must need to use sqlParameterSource
        namedParameterJdbcTemplate.update(query,params,keyHolder,new String [] {"subjectkey"});
        // key holder will help us to get key for the inserted object
        subjectIdNum = String.valueOf(keyHolder.getKey().longValue());
        return subjectIdNum;
    }

}
