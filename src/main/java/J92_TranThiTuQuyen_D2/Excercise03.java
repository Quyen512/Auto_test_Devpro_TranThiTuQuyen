package J92_TranThiTuQuyen_D2;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Excercise03 {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demoqa.com/links");
        Thread.sleep(2000);

        WebElement moved = driver.findElement(By.xpath("//a[text()='Moved']"));
        moved.click();
        Thread.sleep(2000);

        WebElement home = driver.findElement(By.linkText("Home"));
        home.click();
        Thread.sleep(2000);


        WebElement homeSibling = driver.findElement(By.xpath("//a[text()='Home']/following-sibling::a"));
        homeSibling.click();
        Thread.sleep(2000);

        driver.quit();
    }
}