package com.udacity.jwdnd.course1.cloudstorage.dto.home;

import lombok.Data;

@Data
public class CreateCredentialDTO {

    private String integerId;
    private String url;
    private String username;
    private String password;

}
