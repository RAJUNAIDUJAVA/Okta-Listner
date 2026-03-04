package com.okta.oktalistner.service;

import com.okta.oktalistner.model.CreateAccountReply;
import com.okta.oktalistner.model.CreateAccountRequest;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AmcUpdateService {
    @Autowired
    TranscationCoordinatorService txncoordService;
    public CreateAccountReply createAccount(CreateAccountRequest request) {

        CreateAccountReply createAccountReply = null;
        createAccountReply = txncoordService.createAccount(request);
        return createAccountReply;
    }
}
