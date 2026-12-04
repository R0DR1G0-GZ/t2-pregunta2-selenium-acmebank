package com.acmebank;
import org.openqa.selenium.By;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.jupiter.api.AfterEach;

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

    @Test
    void escenario1_loginExitoso() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        assertEquals("Bienvenido, admin", mensaje);
    }

    @Test
    void escenario2_credencialesInvalidas() {
        driver.findElement(By.id("username")).sendKeys("usuarioIncorrecto");
        driver.findElement(By.id("password")).sendKeys("claveIncorrecta");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        assertEquals("Credenciales inválidas", mensaje);
    }

    @Test
    void escenario3_camposVacios() {
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        assertEquals("Todos los campos son obligatorios", mensaje);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}