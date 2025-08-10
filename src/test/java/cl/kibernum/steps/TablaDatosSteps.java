package cl.kibernum.steps;

import java.util.List;
import java.util.Map;
import io.cucumber.datatable.DataTable;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import cl.kibernum.pages.TablaDatos;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TablaDatosSteps {
    private WebDriver driver;
    private TablaDatos tablaDatos;

    @Before
    public void setUp() {
        ChromeOptions chromeOptions = new ChromeOptions();
        driver = new ChromeDriver(chromeOptions);
        tablaDatos = new TablaDatos(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("que el usuario accede al formulario de datos")
    public void que_el_usuario_accede_al_formulario_de_datos() {
        tablaDatos.navigateTo();
    }

    @When("completa los siguientes datos:")
    public void completa_los_siguientes_datos_(DataTable tableData) {
        List<Map<String, String>> rows = tableData.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            String campo = row.get("campo");
            String valor = row.get("valor");
            switch (campo) { // para evitar problemas de mayúsculas
                case "nombre":
                    tablaDatos.enterName(valor);
                    break;
                case "apellido":
                    tablaDatos.enterLastName(valor);
                    break;
                case "email":
                    tablaDatos.enterEmail(valor);
                    break;
                case "edad":
                    int edad = Integer.parseInt(valor);
                    tablaDatos.enterAge(edad);
                    break;
                default:
                    throw new IllegalArgumentException("Campo no reconocido: " + campo);
            }
        }
    }

    @Then("los datos ingresados deben mostrarse correctamente")
    public void los_datos_ingresados_deben_mostrarse_correctamente() {
        System.out.println("Nombre mostrado: " + tablaDatos.getName());
        System.out.println("Apellido mostrado: " + tablaDatos.getLastName());
        System.out.println("Email mostrado: " + tablaDatos.getEmail());
        System.out.println("Edad mostrada: " + tablaDatos.getAge());

    }

}