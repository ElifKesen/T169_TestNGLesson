package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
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

    @Test
    public  void anasayfaBasliktesti(){
        //SENARYO 1:Sayfa basligini kontrol etmek

        String sayfaBasligi=driver.getTitle();
        System.out.println("Sayfa basligi: "+sayfaBasligi);
        Assert.assertTrue(sayfaBasligi.contains("Kiwi.com"),"Sayfanin basligi hatali");
    }

    @Test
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

}
