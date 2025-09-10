package com.udacity.jwdnd.course1.cloudstorage.data.home;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public abstract class AppData {
    public static Map<String, Object> parseTableData(WebElement rowElement, List<WebElement> tableHeaders){
        var dataMap = new HashMap<String, Object>();
        var tableHeadersCopy = new ArrayList<>(tableHeaders);

        var tableDataColumns = rowElement.findElements(By.tagName("td"));
        var tableHeaderColumn = rowElement.findElement(By.tagName("th"));
        tableDataColumns.removeFirst();
        tableHeadersCopy.removeFirst();

        dataMap.put(tableHeadersCopy.getFirst().getText().toLowerCase(), tableHeaderColumn.getText());
        tableHeadersCopy.removeFirst();
        
        while(tableHeadersCopy.size() > 0){
            dataMap.put(tableHeadersCopy.getFirst().getText().toLowerCase(), tableDataColumns.getFirst().getText());
            tableHeadersCopy.removeFirst();
            tableDataColumns.removeFirst();
        }

        return dataMap;
    }
}