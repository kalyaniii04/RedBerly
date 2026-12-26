
package RedBerlyTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1Script {

    public static void main(String[] args) throws InterruptedException {

        ChromeDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(" ");

        Thread.sleep(2000);

        driver.findElement(By.cssSelector("[data-testid='search']")).sendKeys("  RAO ");

        driver.findElement(By.cssSelector("[value='qa']")).click();

        driver.findElement(By.cssSelector("[data-testid='apply-filters']")).click();

        Thread.sleep(1000);

        String name = driver.findElement(By.cssSelector("[data-testid='employee-name']")).getText();

        if(name.equals("Asha Rao")) {
            System.out.println("Correct employee name displayed");
        }
        else {
            System.out.println("Employee name is incorrect");
        }

        String result = driver.findElement(By.cssSelector("[data-testid='result-count']")).getText();

        if(result.equals("1")) {
            System.out.println("Result count is one");
        }
        else {
            System.out.println("Result count is incorrect");
        }

        driver.quit();
    }
}
