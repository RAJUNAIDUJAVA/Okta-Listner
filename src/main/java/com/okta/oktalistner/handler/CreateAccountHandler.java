package com.okta.oktalistner.handler;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.okta.oktalistner.model.CreateAccountReply;
import com.okta.oktalistner.model.CreateAccountRequest;
import com.okta.oktalistner.service.AmcUpdateService;
import org.springframework.amqp.core.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class CreateAccountHandler {
    @Autowired
    AmcUpdateService amcUpdateService;

    private XmlMapper xmlMapper;
    public void handle(Message requestMessage) {


        CreateAccountRequest request;
        String responseXml;

        try{
            request=convertMessagetoObject(requestMessage);
            CreateAccountReply createAccountReply = amcUpdateService.createAccount(request);

        }
        catch (Exception e){
            System.out.println("exception occured while converting from Message to object");
            throw e;
        }

    }

    public CreateAccountRequest convertMessagetoObject(Message message){
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(message.getBody(),CreateAccountRequest.class);
    }
}
