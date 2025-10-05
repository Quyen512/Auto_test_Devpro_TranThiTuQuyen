package J92_TranThiTuQuyen_D2;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Excercise04 {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/checkbox");

        Thread.sleep(3000);

        WebElement homeCheckbox = driver.findElement(By.xpath("//span[text()='Home']/ancestor::label//span[@class='rct-checkbox']"));
        homeCheckbox.click();
        Thread.sleep(2000);

        WebElement documentsToggle = driver.findElement(By.xpath("//span[text()='Documents']/parent::label/following-sibling::button[@title='Toggle']"));
        documentsToggle.click();
        Thread.sleep(2000);

        WebElement downloadsCheckbox = driver.findElement(By.xpath("//span[text()='Downloads']/ancestor::label//span[@class='rct-checkbox']"));
        downloadsCheckbox.click();
        Thread.sleep(2000);

        driver.quit();
    }
}