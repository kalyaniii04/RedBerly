
package RedBerlyTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test2Script {

    public static void main(String[] args) throws InterruptedException {

        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("");
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("[data-testid='search']")).sendKeys("zzz");
        driver.findElement(By.cssSelector("[value='devops']")).click();
        driver.findElement(By.cssSelector("[data-testid='apply-filters']")).click();
        Thread.sleep(1000);
        String name = driver.findElement(By.cssSelector("[data-testid='employee-name']")).getText();
        if(name.equals("No employee found")) {
            System.out.println("No employee found message displayed");
        }
        String result = driver.findElement(By.cssSelector("[data-testid='result-count']")).getText();
        if(result.equals("0")) {
            System.out.println("Result count is zero");
        }
        driver.findElement(By.cssSelector("[data-testid='reset-filters']")).click();
        Thread.sleep(1000);
        WebElement search = driver.findElement(By.cssSelector("[data-testid='search']"));
        if(search.getAttribute("value").equals("")) {
            System.out.println("Search field is blank");
        }
        WebElement team = driver.findElement(By.cssSelector("[value='devops']"));
        if(!team.isSelected()) {
            System.out.println("Team filter is reset");
        }
        List<WebElement> count = driver.findElements(By.xpath("//div[@data-testid='employee-name']"));
        if(count.size() == 5) {
            System.out.println("All five employee names are displayed");
        }
        else {
            System.out.println("Employee count is incorrect");
        }
        String result2 = driver.findElement(
                By.cssSelector("[data-testid='result-count']")).getText();
        if(result2.equals("5")) {
            System.out.println("Result count is five");
        }
        driver.quit();
    }
}
