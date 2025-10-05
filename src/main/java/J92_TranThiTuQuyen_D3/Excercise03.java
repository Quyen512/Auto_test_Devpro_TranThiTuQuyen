package J92_TranThiTuQuyen_D3;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Excercise03 {
        public static void main(String[] args) throws InterruptedException {
            WebDriver driver = new ChromeDriver();
            WebDriverManager.chromedriver().setup();
            driver.get("https://demoqa.com/");
            driver.manage().window().maximize();

            Thread.sleep(3000);

            WebElement clickAlertsandframe = driver.findElement(By.xpath("(//div[@class='card mt-4 top-card'])[3]"));
            clickAlertsandframe.click();
            Thread.sleep(3000);

            WebElement clickAlerts = driver.findElement(By.xpath("//span[text()='Alerts']"));
            clickAlerts.click();
            Thread.sleep(3000);

            WebElement alertButton = driver.findElement(By.xpath("//button[@id='alertButton']"));
            alertButton.click();
            Thread.sleep(2000);
            Alert alert = driver.switchTo().alert();
            alert.accept();
            Thread.sleep(2000);

            WebElement timerAlertButton = driver.findElement(By.xpath("//button[@id='timerAlertButton']"));
            timerAlertButton.click();
            Thread.sleep(6000);
            alert = driver.switchTo().alert();
            alert.accept();
            Thread.sleep(2000);

            WebElement clickFrames = driver.findElement(By.xpath("//span[text()='Frames']"));
            clickFrames.click();
            Thread.sleep(3000);

            WebElement frame1 = driver.findElement(By.xpath("//iframe[@id='frame1']"));
            driver.switchTo().frame(frame1);
            WebElement frameText = driver.findElement(By.xpath("//h1[@id='sampleHeading']"));
            driver.switchTo().defaultContent();

            Thread.sleep(2000);
            driver.close();
        }
    }