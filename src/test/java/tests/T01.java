package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class T01 {
    @Test
    public void test01(){
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://kauf724.com/");

        String bekledigimSonuc="https://kauf724.com/";
        String buldugumSonuc=driver.getCurrentUrl();

        Assert.assertTrue(buldugumSonuc.contains(bekledigimSonuc));
        System.out.println("Her iki URl ayni, dogru sayfa acilmis");

        driver.quit();

    }

}
