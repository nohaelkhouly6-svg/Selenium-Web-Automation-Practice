import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.annotations.Test;

import java.io.File;

public class ElementActions {
    WebDriver driver;
    // ByChained username = new ByChained(By.id("loginForm"), By.id("inputUsername"));
    By username = By.id("inputUsername");
    By password = By.cssSelector("input[type='password']");
    By loginButton = RelativeLocator.with(By.tagName("button")).below(password);
    By fileUpload = By.linkText("7. Upload Files");
    By ChooseFile = By.id("regularFileInput");
    By Credentials = By.tagName("h3");
    // By loginCredentials = new ByAll(By.id("inputUsername"), By.cssSelector("input[type='password']"));


    @Test
    public void testCase() {
        driver = new EdgeDriver();
        maximize();
        navigateTo("https://aa-practice-test-automation.vercel.app/");
        //  findElement(username).sendKeys("ahmed");
        //findElement(username).clear();
       /* findElement(username).sendKeys("admin");
        findElement(password).sendKeys("admin");
        findElement(loginButton).submit();
        findElement(fileUpload).click();
        String userHome = System.getProperty("user.dir");
        System.out.println(userHome);
        findElement(ChooseFile).sendKeys(userHome + File.separator + "src\\test\\resources\\test.txt");

        // findElement(ChooseFile).sendKeys("\"C:\\Users\\nohae\\Downloads\\Test+Automation+Slides+-+Full+Course (3).pdf\"");

        */
        type(username, "admin");
        type(password, "admin");
        clicking(loginButton);
        clicking(fileUpload);
        fileUpload(ChooseFile, "src\\test\\resources\\test.txt");

        // getText(Credentials);
    }

    public WebElement findElement(By by) {
        return driver.findElement(by);
    }

    public void navigateTo(String url) {
        driver.navigate().to(url);
    }

    public void maximize() {
        driver.manage().window().maximize();
    }

    public void clicking(By by) {
        findElement(by).click();
    }

    public void type(By by, String text) {
        findElement(by).sendKeys(text);
    }

    public void clear(By by) {
        findElement(by).clear();
    }

    public void fileUpload(By by, String filePath) {
        clear(by);
        String userHome = System.getProperty("user.dir");
        System.out.println(userHome);
        findElement(ChooseFile).sendKeys(userHome + File.separator + filePath);
    }

    public String getText(By by) {
        System.out.println(findElement(by).getText());
        return findElement(by).getText();
    }

    public void quit() {
        driver.quit();
    }
}
