package com.udacity.jwdnd.course1.cloudstorage.controllers.home;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.udacity.jwdnd.course1.cloudstorage.constants.domain.home.ActiveTab;
import com.udacity.jwdnd.course1.cloudstorage.converter.CredentialConverter;
import com.udacity.jwdnd.course1.cloudstorage.dto.home.CreateCredentialDTO;
import com.udacity.jwdnd.course1.cloudstorage.models.Credential;
import com.udacity.jwdnd.course1.cloudstorage.models.User;
import com.udacity.jwdnd.course1.cloudstorage.services.CredentialService;
import com.udacity.jwdnd.course1.cloudstorage.services.UserService;
import com.udacity.jwdnd.course1.cloudstorage.services.domain.home.HomeService;


@Controller
@RequestMapping("/home/credentials")
public class HomeCredentialController {

    private final CredentialService credentialService;
    private final CredentialConverter credentialConverter;
    private final HomeService homeService;
    private final UserService userService;

    public HomeCredentialController(
        HomeService homeService,
        UserService userService, 
        CredentialService credentialService,
        CredentialConverter credentialConverter
        ){
        this.homeService = homeService;
        this.userService = userService;
        this.credentialService = credentialService;
        this.credentialConverter = credentialConverter;
    }

    @GetMapping("/{credentialId}")
    public String getCredential(@PathVariable String credentialId, Model model){

        System.out.println("Endpoint /home/credentials/{credentialId} reached");
        int credentialIdNumeric = Integer.valueOf(credentialId);

        User user = userService.getCurrentUser();
        Credential credential = 
            credentialService.getUnencryptedCredential(user.getUserId(), credentialIdNumeric);

        model.addAttribute("unencryptedCred",  credential);
        homeService.populateHomePage(model, ActiveTab.CREDENTIALS);
        return "home";
    }

    @PostMapping
    public String createCredential(@ModelAttribute CreateCredentialDTO createCredentialDTO, Model model){

        System.out.println("Endpoint POST /home/credentials reached");
        Credential credential = credentialConverter.fromCreateCredentialDTO(createCredentialDTO);

        User user = userService.getCurrentUser();
        int credentialId = credentialService.createCredential(credential, user.getUserId());
        if(credentialId <= 0){
            return homeService.withErrorOperation("Couldn't create Credential due to a database error", model, ActiveTab.CREDENTIALS);
        }

        return homeService.wtihSuccessOperation(model, ActiveTab.CREDENTIALS);
    }

    @PostMapping("/{credentialId}")
    public String editCredential(@ModelAttribute Credential credential, Model model) {
        //TODO: process POST request
        
        System.out.println("Endpoint POST /home/credentials/{credentialId} reached");

        User user = userService.getCurrentUser();
        if(!credentialService.editCredential(credential, credential.getCredentialId(), user.getUserId())){
            return homeService.withErrorOperation("Couldn't edit the credential with id: " + credential.getCredentialId(), model, ActiveTab.CREDENTIALS);
        }

        return homeService.wtihSuccessOperation(model, ActiveTab.CREDENTIALS);
    }
    

    @GetMapping("/delete/{credentialId}")
    public String deleteCredential(@PathVariable String credentialId, Model model) {
        
        System.out.println("Endpoint /home/notes/delete/{credentialId} reached");

        int credentialIdNumeric = Integer.parseInt(credentialId);
        User user = userService.getCurrentUser();
        if(!credentialService.deleteCredential(credentialIdNumeric, user.getUserId())){
            return homeService.withError("Couldn't delete the credential with id: " + credentialId, model);
        }

        return homeService.wtihSuccessOperation(model, ActiveTab.CREDENTIALS);
    }
    
}
