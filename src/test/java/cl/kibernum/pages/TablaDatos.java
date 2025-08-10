package cl.kibernum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TablaDatos {
    private WebDriver driver;

    private By usernameField = By.xpath("//*[@id='tabla-datos']/tr[1]/td[2]/input");
    private By lastNameField = By.xpath("//*[@id='tabla-datos']/tr[2]/td[2]/input");
    private By emailField = By.xpath("//*[@id='tabla-datos']/tr[3]/td[2]/input");
    private By ageField = By.xpath("//*[@id='tabla-datos']/tr[4]/td[2]/input");
    private By button = By.id("btn-imprimir-datos");

    public TablaDatos(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateTo() {
        driver.get("https://web-actividad-4.netlify.app/");
    }

    public void enterName(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterLastName(String lastname) {
        driver.findElement(lastNameField).sendKeys(lastname);
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterAge(int age) {
        driver.findElement(ageField).sendKeys(String.valueOf(age));
    }

    public void clickButton() {
        driver.findElement(button).click();
    }

    public void dataInput(String username, String lastname, String email, int age) {
        enterName(username);
        enterLastName(lastname);
        enterEmail(email);
        enterAge(age);
        clickButton();
    }

    public String getName() {
        return driver.findElement(usernameField).getText();

    }

    public String getLastName() {
        return driver.findElement(lastNameField).getText();
    }

    public String getEmail() {
        return driver.findElement(emailField).getText();
    }

    public Integer getAge() {
        String value = driver.findElement(ageField).getAttribute("value");
        return Integer.parseInt(value);
    }
}
