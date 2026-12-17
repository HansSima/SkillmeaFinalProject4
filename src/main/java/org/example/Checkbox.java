package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.*;
import static org.junit.Assert.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;


public class Checkbox {
  private WebDriver driver;

  @Before
  public void setUp() throws Exception {
    WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();

  }

  @Test
  public void testCheckbox() throws Exception {
    driver.get("https://www.tutorialspoint.com/selenium/practice/check-box.php");
    driver.findElement(By.xpath("/html/body/main/div/div/div[2]/div/ul/li[1]/span[1]")).click();
    driver.findElement(By.id("c_bf_1")).click();
    //REQ-C1
    assertTrue(driver.findElement(By.id("c_bf_1")).isSelected());

    //REQ-C2
    driver.findElement(By.id("c_bf_2")).click();
    assertTrue(driver.findElement(By.id("c_bs_1")).isSelected());
    driver.findElement(By.id("c_bf_1")).click();
    assertFalse(driver.findElement(By.id("c_bs_1")).isSelected());

    //REQ-C3
    driver.findElement(By.id("c_bs_1")).click();
    assertTrue(driver.findElement(By.id("c_bf_1")).isSelected());
    assertTrue(driver.findElement(By.id("c_bf_2")).isSelected());
    driver.findElement(By.id("c_bs_1")).click();
    assertFalse(driver.findElement(By.id("c_bf_1")).isSelected());
    assertFalse(driver.findElement(By.id("c_bf_2")).isSelected());
  }

  @After
  public void tearDown() throws Exception {
    driver.quit();
  }

}
