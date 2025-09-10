package com.udacity.jwdnd.course1.cloudstorage.utils;

import java.util.Objects;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

public class WebElementUtils {

    public static boolean isPresent(WebElement webElement){
        try{
            return Objects.nonNull(webElement.getTagName());
        }catch(NoSuchElementException exception){
            return false;
        }
    }

}
