package org.example;

import org.openqa.selenium.By;

public class Locators {
    public static final By allRates = By.xpath("//div[2]/div/div[5]/a");
    public static final By usdRateXpath = By.xpath("//div[4]/div/div/table/tbody/tr[3]/td[3]");
    public static final By eurRateXpath = By.xpath("//div[4]/div/div/table/tbody/tr[4]/td[3]");
    public static final By cnyRateXpath = By.xpath("//div[4]/div/div/table/tbody/tr[2]/td[3]");

}
