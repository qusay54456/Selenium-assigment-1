package com.swagLabs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabledTest {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        driver.findElement(By.xpath("//button[text()='Enable']")).click();

        Thread.sleep(5000);

        boolean isEnabled = driver.findElement(By.xpath("//input[@type='text']")).isEnabled();
        System.out.println("Field is enabled: " + isEnabled);

        driver.findElement(By.xpath("//button[text()='Disable']")).click();

        Thread.sleep(5000);

        boolean isDisabled = driver.findElement(By.xpath("//input[@type='text']")).isEnabled();
        System.out.println("Field is enabled: " + isDisabled);
    }
}