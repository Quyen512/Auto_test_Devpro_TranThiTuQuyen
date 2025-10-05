package J92_TranThiTuQuyen_D2;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Excercise02 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        WebDriverManager.chromedriver().setup();

        driver.manage().window().maximize();

        driver.get("https://demoqa.com/buttons");
        Thread.sleep(2000);

        WebElement dbclickme = driver.findElement(By.xpath(" //button[@id='doubleClickBtn']"));
        dbclickme.click();
        Thread.sleep(1000);

        WebElement rightclickme = driver.findElement(By.xpath(" //button[@id='rightClickBtn']"));
        rightclickme.click();
        Thread.sleep(2000);

        WebElement clickme = driver.findElement(By.xpath(" //button[text()='Right Click Me']/parent::div//following-sibling::div/button[text()='Click Me']"));
        clickme.click();
        Thread.sleep(2000);


        driver.close();

    }
}