package com.acmebank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LoginAcmeBankTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() throws Exception {
        driver = new ChromeDriver();                                        // 1 y 2
        driver.manage().window().maximize();                                // 3
        driver.manage().deleteAllCookies();                                 // 4
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));  // 5

        String url = getClass().getClassLoader()
                .getResource("login_acmebank.html").toURI().toString();
        driver.get(url);                                                    // 6
    }

    @Test
    void configuracion_paginaCargada() {
        assertEquals("ACME Bank - Login", driver.getTitle());
    }
}