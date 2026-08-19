package com.hrm.hrm_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class PIM_testcase  extends login_page{
	//ChromeDriver driver;

	public static void main(String[] args) throws InterruptedException {
		PIM_testcase pt=new PIM_testcase();
		pt.launch();
		pt.login_admin();
		Thread.sleep(1000);
		pt.employee_info();

	}
	void employee_info() throws InterruptedException
	{
		Thread.sleep(2000);
		System.out.println("current url="+driver.getCurrentUrl());
		System.out.println("page title="+driver.getTitle());
		 driver.findElement(By.xpath("//span[text()='PIM']")).click();
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("ritesh ");
		 driver.findElement(By.xpath("//input[@class='oxd-input oxd-input--active']")).sendKeys("retesh123");
		 driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[5]/div/div[2]/div/div/input")).sendKeys("maya jagdale");
		 
		 driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[3]/div/div[2]/div/div/div[1]")).click();
		 driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[7]")).click();
		 
		 
		 driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[6]/div/div[2]/div/div/div[1]")).click();
		 driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div")).click();
		 
		 driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[7]/div/div[2]/div/div/div[1]")).click();
		 driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]")).click();
		 
		 driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/button[2]")).click();
		 
		 
	}

}
