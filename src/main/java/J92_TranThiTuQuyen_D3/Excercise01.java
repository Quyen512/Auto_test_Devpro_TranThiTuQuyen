package J92_TranThiTuQuyen_D3;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Excercise01 {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        WebDriverManager.chromedriver().setup();
        driver.get("https://demoqa.com/");
        driver.manage().window().maximize();

        Thread.sleep(2000);

        WebElement clickElement = driver.findElement(By.xpath("(//div[@class='card mt-4 top-card'])[1]"));
        clickElement.click();
        Thread.sleep(2000);

        WebElement clickTextBox = driver.findElement(By.xpath("//span[text()='Text Box']"));
        clickTextBox.click();
        Thread.sleep(2000);



        WebElement fullname = driver.findElement(By.xpath("//input[@id ='userName']"));
        fullname.sendKeys("Tran Thi Tu Quyen");
        Thread.sleep(1000);
        WebElement email = driver.findElement(By.xpath("//input[@id ='userEmail']"));
        email.sendKeys("quyenttt@gmail.com");
        Thread.sleep(1000);
        WebElement currentaddress = driver.findElement(By.xpath("//textarea[@id ='currentAddress']"));
        currentaddress.sendKeys("Hai Duong");
        Thread.sleep(1000);
        WebElement permanentaddress = driver.findElement(By.xpath("//textarea[@id ='permanentAddress']"));
        permanentaddress.sendKeys("Viet Nam");



        WebElement button = driver.findElement(By.xpath("//button[@id='submit']"));
        button.click();
        Thread.sleep(5000);


        driver.close();
    }

}