package J92_TranThiTuQuyen_D3;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class Excercise04 {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        WebElement clickElements = driver.findElement(By.xpath("(//div[@class='card mt-4 top-card'])[1]"));
        clickElements.click();
        Thread.sleep(3000);

        // Click Browser Windows trong menu
        WebElement clickBrowserWindows = driver.findElement(By.xpath("//span[text()='Browser Windows']"));
        clickBrowserWindows.click();
        Thread.sleep(3000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(2000);

        String mainWindow = driver.getWindowHandle();

        WebElement newTabButton = driver.findElement(By.xpath("//button[@id='tabButton']"));
        newTabButton.click();
        Thread.sleep(2000);

        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        WebElement sampleText = driver.findElement(By.xpath("//h1[@id='sampleHeading']"));
        Thread.sleep(2000);

        driver.close();

        driver.switchTo().window(mainWindow);
        Thread.sleep(2000);

        driver.close();
    }
}

