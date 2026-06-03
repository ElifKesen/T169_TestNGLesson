package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class Kiwi {

    WebDriver driver;

    @BeforeMethod
    public void  setUp(){
        driver=new ChromeDriver(); // tarayiciyi baslatiyoruz
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.kiwi.com/en/");

        //Cerez popup inin kabul etme kodu. Acilan kutucukta mavi Accept butonuna tikliyoruz
   try {
         WebElement kabulEtButonu =driver.findElement(By.xpath("//button[@data-test='CookiesPopup-Accept']"));
         kabulEtButonu.click();
     }catch (Exception e){
    System.out.println("PopUp acilmadi, teste devam ediyoruz");
   }


    }

    @Test (priority = 1)
    public  void anasayfaBasliktesti(){
        //SENARYO 1:Sayfa basligini kontrol etmek

        String sayfaBasligi=driver.getTitle();
        System.out.println("Sayfa basligi: "+sayfaBasligi);
        Assert.assertTrue(sayfaBasligi.contains("Kiwi.com"),"Sayfanin basligi hatali");
    }

    @Test (priority = 2)
    public void tekYonUcusSecmetesti() throws InterruptedException {
        //SENARYO 2:ucus tipini tek yön secme

        //return yazan alanin herhangi bir yerine tikliyoruz,
        // böylece dropdouw menü acilacak ve oneway secebilecegiz
        WebElement ucustipiMenusu=driver.findElement(By.xpath("//div[@data-test='SearchFormModesPicker-active-return']"));
        ucustipiMenusu.click();

        Thread.sleep(1500);

        WebElement tekYönSecenegi=driver.findElement(By.xpath("//span[text()='One-way']"));
        tekYönSecenegi.click();

        Thread.sleep(2500);
        //Menüdeki oneway in oldugunu dogrula
        WebElement yeniucusTipi=driver.findElement(By.xpath("//div[text()='One-way']"));
        Assert.assertTrue(yeniucusTipi.isDisplayed());

    }

    @Test (priority = 3)
    public void magazinelinkiAcmatesti() throws InterruptedException {
        driver.findElement(By.xpath("(//a[contains(.,'Magazine')])[2]")).click();
        Thread.sleep(2500);

        //Acilan tüm sekmelerin kimliklerini alir ve en son döngüde en son actigi sekmenin kimligi olur
        for (String pencerekimligi : driver.getWindowHandles()) {
            driver.switchTo().window(pencerekimligi);
        }

       WebElement categoriesBasligi =driver.findElement(By.xpath("//*[text()=' Categories ']"));

        Actions actions=new Actions(driver);
        actions.scrollToElement(categoriesBasligi).perform();
        Thread.sleep(2500);
        Assert.assertTrue(categoriesBasligi.isDisplayed());
        System.out.println("Categories basligi göründü");
    }

    @AfterMethod
    public void tearDown() {
        //test bittiginde tarayiciyi kapatma kodu yaziyoruz
        if (driver != null) {
            driver.quit();
        }
    }

}
