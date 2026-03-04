package com.okta.oktalistner.model.oktaResponse;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OktaAccount {
    @JsonProperty("userId")
    String userid;
    @JsonProperty("password")
    String password;
    @JsonProperty("firstName")
    String firstName;
    @JsonProperty("lastName")
    String lastName;
    @JsonProperty("employeeType")
    String employeeType;
    @JsonProperty("org")
    String org;
    @JsonProperty("requestOrigin")
    String requestOrigin;

}
