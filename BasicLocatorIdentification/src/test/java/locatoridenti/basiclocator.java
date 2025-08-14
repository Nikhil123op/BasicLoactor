package locatoridenti;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class basiclocator {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	//	driver.get("file:///C:/Users/nikhi/Downloads/assignment%20(2).html");
//que1
		/*    driver.findElement(By.id("btn1")).click();
		driver.findElement(By.name("submit")).click();
	    driver.findElement(By.className("btn-class")).click();
		driver.findElement(By.tagName("button")).click();
   //     driver.findElement(By.linkText("Udhar")).click();*/
	//	driver.findElement(By.xpath("//table[@id=\"sampleTable\"]//tbody/tr[2]"));
//		WebElement country = driver.findElement(By.xpath("//table[@id='sampleTable']/tbody/tr[3]/td[3]"));
//		System.out.print(country.getText());
		
    //ques3  
     //   driver.findElement(By.className("text-field")).sendKeys("nikhil");
     //  driver.findElement(By.cssSelector("input[type='text']")).sendKeys("nikhil");
  // ques4     
	//	driver.findElement(By.partialLinkText("View more det")).click();
     //   driver.findElement(By.xpath("//a[contains(text(),'View more details')]")).click();
	//ques5
		driver.findElement(By.xpath("//span[text()='Product 1']"));
//		List<WebElement> product = driver.findElements(By.xpath("//div[@class=\"products\"]//span"));
//		System.out.print(product.size());
	//ques6
	//	driver.findElement(By.xpath("//input[@type='checkbox']")).click();
	 //   driver.findElement(By.xpath("//label[@text()='Male']/../input")).click();
	    //ques7
		//driver.findElement(By.xpath("//div[@class=\\\"parent\\\"]//div[@class=\\\"child\\\"]//butto[@id='btnChild']")).click();
  //ques8
	    //    driver.findElement(By.xpath("//button[@type='submit']")).click();
     //   driver.findElement(By.xpath("//input[@placeholder='Search here']")).sendKeys("nikhil");
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
     	driver.get("https://en-gb.facebook.com/r.php?entry_point=login");
		driver.findElement(By.xpath("//label[text()='Male']//input[@type='radio']")).click();
	
		
		
		
		
		
		
		
		
		
		
		
		driver.get("https://www.easemytrip.com/");
		driver.findElement(By.id("ddate")).click();
        driver.findElement(By.xpath("//div[text()=Jul 2025/../..//li[text()='24']")).click();
	}

}
