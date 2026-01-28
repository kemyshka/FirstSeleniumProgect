import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;



    public class HW {
        WebDriver driver;
        @BeforeMethod
        public void setUp(){
            driver= new ChromeDriver();
            driver.get("https://demowebshop.tricentis.com/");
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        }
        @AfterMethod
        public void tearDown(){
            if (driver != null){
                driver.quit();
            }
        }
        @Test
        public void findElementByTagName(){
            WebElement h2 = driver.findElement(By.tagName("h2"));
            System.out.println(h2.getText());
            WebElement h3 = driver.findElement(By.tagName("h3"));
            System.out.println(h3.getText());
            WebElement link = driver.findElement(By.tagName("strong"));
            System.out.println(link.getAttribute("class"));
        }

        @Test
        public void findElementByID(){
            WebElement element = driver.findElement(By.id("small-searchterms"));
            System.out.println(element.getAttribute("id"));
            WebElement element1 = driver.findElement(By.id("newsletter-email"));
            System.out.println(element1.getAttribute("id"));
            WebElement element2 = driver.findElement(By.id("vote-poll-1"));
            System.out.println(element2.getAttribute("id"));
        }
        @Test
        public void findElementByClassName(){
            WebElement topic = driver.findElement(By.className("topic-html-content-header"));
            System.out.println(topic.getText());
            WebElement inactive = driver.findElement(By.className("inactive"));
            System.out.println(inactive.getText());
            WebElement footer = driver.findElement(By.className("footer-poweredby"));
            System.out.println(footer.getText());
            WebElement poll = driver.findElement(By.className("poll-display-text"));
            System.out.println(poll.getText());


        }
        @Test
        public void findElementByCssSelector() {
           // tag name
            driver.findElement(By.cssSelector("h2"));
            driver.findElement(By.cssSelector("h3"));
            driver.findElement(By.cssSelector("strong"));

            // id
            driver.findElement(By.cssSelector("#small-searchterms"));
            driver.findElement(By.cssSelector("#newsletter-email"));
            driver.findElement(By.cssSelector("#vote-poll-1"));

            // class name
            driver.findElement(By.cssSelector(".topic-html-content-header"));
            driver.findElement(By.cssSelector(".inactive"));
            driver.findElement(By.cssSelector(".footer-poweredby"));
            driver.findElement(By.cssSelector(".poll-display-text"));
}

        @Test
        public void findElementByXPath() {
            // tag name
            driver.findElement(By.xpath("//h2"));
            driver.findElement(By.xpath("//h3"));
            driver.findElement(By.xpath("//strong"));

            // id
            driver.findElement(By.xpath("//*[@id='small-searchterms']"));
            driver.findElement(By.xpath("//*[@id='newsletter-email']"));
            driver.findElement(By.xpath("//*[@id='vote-poll-1']"));

            // class name
            driver.findElement(By.xpath("//*[contains(@class,'topic-html-content-header')]"));
            driver.findElement(By.xpath("//*[contains(@class,'inactive')]"));
            driver.findElement(By.xpath("//*[contains(@class,'footer-poweredby')]"));
            driver.findElement(By.xpath("//*[contains(@class,'poll-display-text')]"));
        }
    }
