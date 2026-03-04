package com.okta.oktalistner.service;

import com.okta.oktalistner.model.oktaResponse.OktaAccount;
import com.okta.oktalistner.model.oktaResponse.OktaUserResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.ObjectMapper;

@Service
public class OktaAccessService {
    public OktaUserResponse getAccount(String enrollLoginId) {
        ObjectMapper mapper = new ObjectMapper();
        OktaUserResponse result = new OktaUserResponse();
        HttpHeaders httpHeaders = new HttpHeaders();
        HttpEntity<OktaAccount> request = new HttpEntity<>(null,httpHeaders);
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> exchange = restTemplate.exchange("http://localhost:8084/okta/get", HttpMethod.GET,request,String.class);
        result = mapper.readValue(exchange.getBody(), OktaUserResponse.class);
        System.out.println(result);
        return result;
    }
}
