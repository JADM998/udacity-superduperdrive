package com.udacity.jwdnd.course1.cloudstorage.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.udacity.jwdnd.course1.cloudstorage.config.ApplicationVariables;
import com.udacity.jwdnd.course1.cloudstorage.mappers.CredentialMapper;
import com.udacity.jwdnd.course1.cloudstorage.models.Credential;

@Service
public class CredentialService {

    private final CredentialMapper credentialMapper;
    private final EncryptionService encryptionService;
    private final ApplicationVariables applicationVariables;

    public CredentialService(
        CredentialMapper credentialMapper,
        EncryptionService encryptionService,
        ApplicationVariables applicationVariables
    ){
        this.credentialMapper = credentialMapper;
        this.encryptionService = encryptionService;
        this.applicationVariables = applicationVariables;
    }

    public List<Credential> getCredentials(int userId){
        return credentialMapper.getHashedCredentials(userId);
    }

    public Credential getUnencryptedCredential(int userId, int credentialId){
        Credential credential = credentialMapper.getHashedCredential(userId, credentialId);

        var appKey = applicationVariables.getEncryptionKey();
        var encryptedAESKey = credential.getKey();
        var aesKey = encryptionService.decryptValue(encryptedAESKey, appKey);
        var encryptedPassword = credential.getPassword();
        var password = encryptionService.decryptValue(encryptedPassword, aesKey);

        credential.setPassword(password);

        return credential;
    }

    public boolean deleteCredential(int credentialId, int userId){
        return credentialMapper.delete(credentialId, userId) > 0;
    }

    public int createCredential(Credential credential, int userId){
        Credential createdCredential = new Credential();
        createdCredential.setUserId(userId);
        createdCredential.setUrl(credential.getUrl());
        createdCredential.setUsername(credential.getUsername());

        encryptPassword(createdCredential, credential.getPassword());

        return credentialMapper.create(createdCredential);
    }

    public boolean editCredential(Credential credential, int credentialId, int useId){
        Credential editedCredential = new Credential();
        editedCredential.setCredentialId(credentialId);
        editedCredential.setUserId(useId);
        editedCredential.setUrl(credential.getUrl());
        editedCredential.setUsername(credential.getUsername());

        encryptPassword(editedCredential, credential.getPassword());

        return credentialMapper.edit(editedCredential) > 0;
    }

    private void encryptPassword(Credential credential, String password){
        var appKey = applicationVariables.getEncryptionKey();
        var aesKey = encryptionService.generateAESKey();
        var encryptedAESKey = encryptionService.encryptValue(aesKey, appKey);
        var ecnryptedPassword = encryptionService.encryptValue(password, aesKey);

        credential.setKey(encryptedAESKey);
        credential.setPassword(ecnryptedPassword);
    }
}
