package com.devstack.selenium.browsercommandstest;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;

public class BrowserCommands {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = WebDriverManager.chromedriver().create();
        //driver.get(url)
        driver.get("https://www.ebay.com/");
        Thread.sleep(3000);
        //driver.getCurrentUrl();
        String currentUrl= driver.getCurrentUrl();
        System.out.println(currentUrl);
        //driver.getTitle()
        String getTitle = driver.getTitle();
        System.out.println(getTitle);
        //driver.close()
        //driver.quite()

    }


}
