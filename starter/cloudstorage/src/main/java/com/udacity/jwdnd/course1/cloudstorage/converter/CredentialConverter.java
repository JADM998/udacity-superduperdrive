package com.udacity.jwdnd.course1.cloudstorage.converter;

import org.springframework.stereotype.Component;

import com.udacity.jwdnd.course1.cloudstorage.dto.home.CreateCredentialDTO;
import com.udacity.jwdnd.course1.cloudstorage.models.Credential;

@Component
public class CredentialConverter {

    public Credential fromCreateCredentialDTO(CreateCredentialDTO createCredentialDTO){

        Credential credential = new Credential();
        credential.setUrl(createCredentialDTO.getUrl());
        credential.setPassword(createCredentialDTO.getPassword());
        credential.setUsername(createCredentialDTO.getUsername());

        return credential;
    }

}
