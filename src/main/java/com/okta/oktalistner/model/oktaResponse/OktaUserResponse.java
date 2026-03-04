package com.okta.oktalistner.model.oktaResponse;

import lombok.Data;

@Data
public class OktaUserResponse {
    String userId;
    String firstName;
    String lastName;
    String employmentType;
    String org;
    String email;
}
