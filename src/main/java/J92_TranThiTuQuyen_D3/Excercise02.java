package J92_TranThiTuQuyen_D3;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Excercise02 {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demoqa.com/");
        Thread.sleep(2000);

        WebElement elementsCard = driver.findElement(By.xpath("(//div[@class='card mt-4 top-card'])[1]"));
        elementsCard.click();
        Thread.sleep(1000);

        WebElement checkBoxMenu = driver.findElement(By.xpath("(//li[@class='btn btn-light '])[2]"));
        checkBoxMenu.click();
        Thread.sleep(1000);

        WebElement toggleHome = driver.findElement(By.xpath("//button[@title='Toggle']"));
        toggleHome.click();
        Thread.sleep(500);

        WebElement toggleDesktop = driver.findElement(By.xpath("//span[text()='Desktop']/ancestor::span/button[@title='Toggle']"));
        toggleDesktop.click();
        Thread.sleep(500);

        WebElement commandsCheckbox = driver.findElement(By.xpath("(//span[@class='rct-checkbox'])[4]"));
        commandsCheckbox.click();
        Thread.sleep(500);

        WebElement checkboxResult = driver.findElement(By.id("result"));

        WebElement radioButtonMenu = driver.findElement(By.xpath("(//li[@class='btn btn-light '])[3]"));
        radioButtonMenu.click();
        Thread.sleep(1000);

        WebElement radioYes = driver.findElement(By.id("yesRadio"));
        radioYes.click();
        Thread.sleep(500);

        WebElement radioImpressive = driver.findElement(By.xpath("//label[text()='Impressive']/ancestor::div//label[@for='impressiveRadio']"));
        radioImpressive.click();
        Thread.sleep(500);

        WebElement radioResult = driver.findElement(By.className("text-success"));
        driver.close();
    }
}