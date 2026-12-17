import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class CheckboxTest {
    private WebDriver driver;

    @Before
    public void setUp() throws Exception {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @After
    public void tearDown() throws Exception {
        driver.quit();
    }

    @Given("Uzivatel je na strance tutorialpoint checkbox")
    public void uzivatelJeNaStranceTutorialpointCheckbox() {
        driver.get("https://www.tutorialspoint.com/selenium/practice/check-box.php");
    }

    @When("Uzivatel klikne na tlacitko plus pro rozbaleni nabidky")
    public void uzivatelKlikneNaTlacitkoPlusProRozbaleniNabidky() {
        driver.findElement(By.xpath("/html/body/main/div/div/div[2]/div/ul/li[1]/span[1]")).click();
    }

    @And("Uzivatel zaklikne checkbox s id {string}")
    public void uzivatelZaklikneCheckboxSId(String id) {
        driver.findElement(By.id(id)).click();
    }

    @Then("Uzivatel vidi zaskrtnuty box s id {string}")
    public void uzivatelVidiZaskrtnutyBoxSId(String id) {
        assertTrue(driver.findElement(By.id(id)).isSelected());
    }

    @Then("Uzivatel vidi odskrtnuty box s id {string}")
    public void uzivatelVidiOdskrtnutyBoxSId(String id) {
        assertFalse(driver.findElement(By.id(id)).isSelected());
    }
}
