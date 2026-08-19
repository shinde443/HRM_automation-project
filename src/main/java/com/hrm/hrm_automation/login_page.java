package com.hrm.hrm_automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class login_page {

    ChromeDriver driver;

    public static void main(String[] args) throws InterruptedException {

        login_page lp = new login_page();

        lp.launch();
        lp.login_admin();
    }

    void launch() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    void login_admin() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Username
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("username"))).sendKeys("Admin");

        // Password
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("password"))).sendKeys("admin123");

        // Login button
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[type='submit']"))).click();
    }
}