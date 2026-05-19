import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class DropDown {


    WebDriver driver;

    @Test
    public void testDrop() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://aa-practice-test-automation.vercel.app/Pages/dropDown.html");
        new Select(driver.findElement(By.className("container"))).selectByValue("2");


    }

    public void quit() {
        driver.quit();
    }
}
//the tag must be <select> to use the select class and the options must be <option> to be able to select them
//if not handle it manually