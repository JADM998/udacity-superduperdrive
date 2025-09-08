package com.udacity.jwdnd.course1.cloudstorage.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Data;

@Data
@Configuration
@ConfigurationProperties(prefix = "application")
public class ApplicationVariables {

    private String encryptionKey;

}
