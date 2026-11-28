package Practice;

import com.sdet.tests.base.BaseTest;
import com.sdet.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.util.List;

public class TestClass extends BaseTest {
@Test
public void openWebsite(){
    WebDriver driver = DriverFactory.getDriver();
    driver.get("https://automationexercise.com/");
    List<WebElement> testCasebtn= driver.findElements(By.xpath("//button[@class='btn btn-success' and normalize-space()='Test Cases']"));
    System.out.println(testCasebtn.size());
    WebElement firstButton = testCasebtn.get(0);
    System.out.println(firstButton.isDisplayed());
    System.out.println(firstButton.isEnabled());

}

}

