import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class SelenuimActions {
    WebDriver driver;
    By rightClick = By.id("riClickBtn");
    By doubleClick = By.id("dblClickBtn");
    By drag = By.cssSelector("[alt='my Image']");
    By DropZone = By.id("dropZone");
    By Scrollme = By.id("scroll_text");

    @Test
    public void testMethod() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://aa-practice-test-automation.vercel.app/Pages/mouse.html");
        Actions action = new Actions(driver);
        action.doubleClick(driver.findElement(doubleClick)).perform();
        action.contextClick(driver.findElement(rightClick)).perform();
    }

    @Test
    public void dragDrop() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://aa-practice-test-automation.vercel.app/Pages/dragDrop.html");
        Actions action = new Actions(driver);
        action.dragAndDrop(driver.findElement(drag), driver.findElement(DropZone)).perform();
    }

    @Test
    public void scroll() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://aa-practice-test-automation.vercel.app/Pages/scrolling.html");
        Actions action = new Actions(driver);
        action.scrollToElement(driver.findElement(Scrollme)).perform();
        driver.findElement(Scrollme).sendKeys("Hi");
    }

    public void quit() {
        driver.quit();
    }
}
