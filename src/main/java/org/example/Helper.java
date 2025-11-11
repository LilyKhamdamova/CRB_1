package org.example;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Helper {
    private WebDriver driver;

  public Helper(WebDriver driver) {
        this.driver = driver;
    }

  public void openCBR() {
        driver.get(Environment.URL_CBR_RU);
        WebElement element = driver.findElement(Locators.allRates);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        driver.findElement(Locators.allRates).click();

  }

    public JsonObject getRates() throws IOException {
        double usd = Double.parseDouble(driver.findElement(Locators.usdRateXpath).getText().replace(",", "."));
        double eur = Double.parseDouble(driver.findElement(Locators.eurRateXpath).getText().replace(",", "."));
        double cny = Double.parseDouble(driver.findElement(Locators.cnyRateXpath).getText().replace(",", "."));

        JsonObject json = new JsonObject();
        json.addProperty("USD", usd);
        json.addProperty("EUR", eur);
        json.addProperty("CNY", cny);

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        String filePath = "testResult/rates_" + timestamp + ".json";

        try (FileWriter writer = new FileWriter(filePath)) {
            new Gson().toJson(json, writer);
        }

        return json;
    }

    public void compareWithEtalon(JsonObject current, String etalonFile) throws IOException {
        Gson gson = new Gson();
        JsonObject etalon = gson.fromJson(new FileReader(etalonFile), JsonObject.class);

        for (String key : current.keySet()) {
            double currentValue = current.get(key).getAsDouble();
            double etalonValue = etalon.get(key).getAsDouble();
            if (currentValue != etalonValue) {
                System.out.println("Различие по " + key + ": текущий=" + currentValue + ", эталон=" + etalonValue);
            }
        }
    }
}