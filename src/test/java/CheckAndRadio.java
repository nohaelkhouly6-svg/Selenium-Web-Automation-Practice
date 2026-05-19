import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class CheckAndRadio {


    WebDriver driver;

    By noFancheck = By.id("noClub");
    By Ahly = By.id("Ahly");
    By HighSchool = By.id("radio-button-1");

    @Test
    public void checkbox() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://aa-practice-test-automation.vercel.app/Pages/checkbox_Radio.html");
        driver.findElement(noFancheck).click();
        driver.findElement(Ahly).isSelected();
        System.out.println("Ahly is selected: " + driver.findElement(Ahly).isSelected());

    }


    @Test
    public void radiobutton() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://aa-practice-test-automation.vercel.app/Pages/checkbox_Radio.html");
        driver.findElement(HighSchool).isSelected();
        System.out.println("High School is selected: " + driver.findElement(HighSchool).isSelected());
        driver.findElement(HighSchool).click();
        driver.findElement(HighSchool).isSelected();
        System.out.println("High School is selected: " + driver.findElement(HighSchool).isSelected());

    }

    public void quit() {
        driver.quit();
    }
}
