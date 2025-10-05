package J92_TranThiTuQuyen_D2;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Excercise05 {
        public static void main(String[] args) throws InterruptedException {
            WebDriverManager.chromedriver().setup();
            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();

            // 2. Mở trang Radio Button
            driver.get("https://demoqa.com/radio-button");
            Thread.sleep(1000);

            WebElement yesInput = driver.findElement(By.id("yesRadio"));
            yesInput.click();
            Thread.sleep(1000);

            WebElement impressiveLabel = driver.findElement(By.xpath("//label[text()='Impressive']/ancestor::div//label[@for='impressiveRadio']"));
            impressiveLabel.click();
            Thread.sleep(1000);

            WebElement yesLabel = driver.findElement(By.xpath("//input[@id='yesRadio']/following-sibling::label[@for='yesRadio']"));
            yesLabel.click();
            Thread.sleep(1000);
            driver.close();
        }
    }


