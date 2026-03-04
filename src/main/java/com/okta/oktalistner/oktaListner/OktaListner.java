package com.okta.oktalistner.listner;

import com.okta.oktalistner.handler.CreateAccountHandler;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OktaListner {
    @Autowired
    CreateAccountHandler createAccountHandler;
    @RabbitListener(queues = "okta-publisher-queue")
    public void receiveMessage(Message requestMessage){

        try{
            processMessage(requestMessage);
        }

        catch (Exception e){
            System.out.println("exception occured while processing the message");
            throw e;
        }

    }

    private void processMessage(Message requestMessage) {

        String messageId= requestMessage.getMessageProperties().getMessageId();
        createAccountHandler.handle(requestMessage);
    }
}
