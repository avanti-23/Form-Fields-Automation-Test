package com.form;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class FormSubmit {
public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice-automation.com/form-fields/");
		
		WebElement Username = driver.findElement(By.id("name-input"));
		Username.sendKeys("Avantika");
		WebElement Password = driver.findElement(By.xpath("//*[@id=\"feedbackForm\"]/label[2]/input"));
		Password.sendKeys("12345");
		WebElement drinkCheckbox1 = driver.findElement(By.xpath("//*[@id=\"drink1\"]"));
		drinkCheckbox1.click();
		WebElement drinkCheckbox2 = driver.findElement(By.xpath("//*[@id=\"drink3\"]"));
		drinkCheckbox2.click();
		Actions act = new Actions(driver);

		WebElement radioColor = driver.findElement(By.id("color1"));

		act.moveToElement(radioColor).click().perform();
		WebElement dropdown = driver.findElement(By.id("automation"));
		Select select = new Select(dropdown);
		select.selectByVisibleText("Yes");
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("ava@gmail.com");
		WebElement message = driver.findElement(By.id("message"));
		message.sendKeys("Hello !");
		
		Thread.sleep(2000);
		WebElement SubmitButton = driver.findElement(By.xpath("//*[@id=\"submit-btn\"]"));
		SubmitButton.click();
		Thread.sleep(2000);
		
		Alert a1 = driver.switchTo().alert();
		System.out.println(a1.getText());
		//driver.quit();
		
	}
}
