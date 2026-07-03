package tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class FlipkartDemo {
		
	@Test
	public void flipkartTask() throws InterruptedException, IOException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		
		Thread.sleep(4000);
		WebElement popup = driver.findElement(By.cssSelector(".q7ywiQ"));
		WebElement close = driver.findElement(By.xpath("//span[@role=\"button\"]"));
		if(popup.isDisplayed()) {
			close.click();
		}
		
		Thread.sleep(4000);
		WebElement search = driver.findElement(By.xpath("(//input[@name='q'][1])"));
		search.click();
		search.sendKeys("Iphone15");
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//li[@class='Swx5kP'][1]")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@data-tkid, 'MOBGTAGPTB3VS24W.SEARCH')]"))).click();
		
		Set<String> windows = driver.getWindowHandles();

		for(String window : windows)
		{
		    driver.switchTo().window(window);
		}
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[style=\"align-items: center; justify-content: center; z-index: 2; border-color: rgb(214, 214, 214); height: 32px; width: 32px; border-radius: 8px; border-width: 0px;\"]"))).click();
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		String fileName = "Screenshot_" + System.currentTimeMillis() + ".png";
		File dest = new File("src\\test\\resources\\Screenshots\\" + fileName);
		FileUtils.copyFile(src, dest);
	
		
		driver.quit();
		
	}
}
