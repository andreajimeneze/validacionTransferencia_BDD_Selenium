package cl.kibernum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Transferencia {
    private WebDriver driver;

    private By amountField = By.id("monto");
    private By countField = By.id("cuenta");
    private By btnTransfer = By.xpath("//form[@id='form-transferencia']//button[@type='submit']");
    private By successMessage = By.id("resultado-transferencia");

    public Transferencia(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateTo() {
        driver.get("https://web-actividad-4.netlify.app/");
    }

    public void enterAmount(int amount) {
        driver.findElement(amountField).sendKeys(String.valueOf(amount));
    }

    public void enterCountNumber(String count) {
        driver.findElement(countField).sendKeys(count);
    }

    public void clickTransfer() {
        driver.findElement(btnTransfer).click();
    }

    public String getSuccessTransferMessage() {
        return driver.findElement(successMessage).getText();
    }

    public void transfer(int amount, String count) {
        enterAmount(amount);
        enterCountNumber(count);
        clickTransfer();
    }
}
