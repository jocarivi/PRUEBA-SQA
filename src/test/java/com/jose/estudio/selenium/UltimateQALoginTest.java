package com.jose.estudio.selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;


public class UltimateQALoginTest {
    
    private WebDriver driver;
    private WebDriverWait wait;
    
        @BeforeEach
    public void setUp() {
        System.out.println("🚀 INICIANDO NUEVO TEST - Configurando WebDriver...");
        
        WebDriverManager.chromedriver().setup();
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
    
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        
        System.out.println("✅ WebDriver configurado correctamente");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }
    
    @AfterEach
    public void tearDown() {
        System.out.println("🔚 FINALIZANDO TEST - Cerrando WebDriver...");
        if (driver != null) {
            driver.quit();
            System.out.println("✅ WebDriver cerrado correctamente");
        }
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }
    
        @Test
    public void testUsuarioVacio() {
        System.out.println("🔍 INICIANDO TEST: Usuario Vacío");
        System.out.println("📝 Escenario: Campo usuario vacío, contraseña llena");
        
        driver.get("https://courses.ultimateqa.com/users/sign_in");
        System.out.println("🌐 Navegando a la página de login...");
        
        var passwordField = driver.findElement(org.openqa.selenium.By.xpath("//input[@type='password' and @placeholder='Password']"));
        passwordField.sendKeys("password123");
        System.out.println("🔑 Llenando campo contraseña...");
        
        var submitButton = driver.findElement(org.openqa.selenium.By.xpath("//form//button[@type='submit']"));
        submitButton.click();
        System.out.println("🚀 Enviando formulario...");
        
        var errorMessage = wait.until(org.openqa.selenium.support.ui.ExpectedConditions.presenceOfElementLocated(
            org.openqa.selenium.By.xpath("//p[@class='message-text']")
        ));
        
        String errorText = errorMessage.getText();
        System.out.println("❌ Mensaje de error capturado: '" + errorText + "'");
        
        assertEquals("Invalid email or password.", errorText, 
                    "Debe mostrar mensaje de error cuando el usuario está vacío");
        
        System.out.println("✅ TEST EXITOSO: Usuario Vacío - Mensaje de error validado correctamente");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }
    
        @Test
    public void testContrasenaVacia() {
        System.out.println("🔍 INICIANDO TEST: Contraseña Vacía");
        System.out.println("📝 Escenario: Campo usuario lleno, contraseña vacía");
        
        driver.get("https://courses.ultimateqa.com/users/sign_in");
        System.out.println("🌐 Navegando a la página de login...");
        
        var userField = driver.findElement(org.openqa.selenium.By.xpath("//input[@type='email' and @placeholder='Email']"));
        userField.sendKeys("test@example.com");
        System.out.println("📧 Llenando campo usuario con: test@example.com");
        
        var submitButton = driver.findElement(org.openqa.selenium.By.xpath("//form//button[@type='submit']"));
        submitButton.click();
        System.out.println("🚀 Enviando formulario...");
        
        var errorMessage = wait.until(org.openqa.selenium.support.ui.ExpectedConditions.presenceOfElementLocated(
            org.openqa.selenium.By.xpath("//p[@class='message-text']")
        ));
        
        String errorText = errorMessage.getText();
        System.out.println("❌ Mensaje de error capturado: '" + errorText + "'");
        
        assertEquals("Invalid email or password.", errorText, 
                    "Debe mostrar mensaje de error cuando la contraseña está vacía");
        
        System.out.println("TEST EXITOSO: Contraseña Vacía - Mensaje de error validado correctamente");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }
    
        @Test
    public void testLoginExitoso() {
        System.out.println("🔍 INICIANDO TEST: Login Exitoso");
        System.out.println("📝 Escenario: Ambos campos llenos con credenciales válidas");
        
        driver.get("https://courses.ultimateqa.com/users/sign_in");
        System.out.println("Navegando a la página de login");
        
        var userField = driver.findElement(org.openqa.selenium.By.xpath("//input[@type='email' and @placeholder='Email']"));
        userField.sendKeys("jrviloria0599@gmail.com");
        System.out.println("📧 Llenando campo usuario con: jrviloria0599@gmail.com");
        
        var passwordField = driver.findElement(org.openqa.selenium.By.xpath("//input[@type='password' and @placeholder='Password']"));
        passwordField.sendKeys("prueba123");
        System.out.println("🔑 Llenando campo contraseña...");
        
        var submitButton = driver.findElement(org.openqa.selenium.By.xpath("//form//button[@type='submit']"));
        submitButton.click();
        System.out.println("🚀 Enviando formulario...");
        
        System.out.println("⏳ Esperando redirección al dashboard...");
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.urlToBe("https://courses.ultimateqa.com/collections"));
        
        String currentUrl = driver.getCurrentUrl();
        System.out.println("🔗 URL actual: " + currentUrl);
        assertEquals("https://courses.ultimateqa.com/collections", currentUrl, 
                    "Debe redirigir al dashboard después del login exitoso");
        
        String pageTitle = driver.getTitle();
        System.out.println("📄 Título de la página: " + pageTitle);
        assertTrue(pageTitle.contains("UltimateQA"), "El título debe contener 'UltimateQA'");
        
        System.out.println("TEST EXITOSO: Login Exitoso - Redirección al dashboard validada correctamente");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }
} 