
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BankLoginTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("file:///Users/suvathipandi/eclipse-workspace/BankTest/index.html");

        driver.findElement(By.id("username")).sendKeys("admin");

        driver.findElement(By.id("password")).sendKeys("1234");

        driver.findElement(By.id("login")).click();

        String result = driver.findElement(By.id("result")).getText();

        System.out.println("Login Test Result: " + result);

        if (result.equals("Login Successful!")) {
                   System.out.println("TEST CASE: PASS");
               } else {
                   System.out.println("TEST CASE: FAIL");
               }

        driver.quit();
    }
}
