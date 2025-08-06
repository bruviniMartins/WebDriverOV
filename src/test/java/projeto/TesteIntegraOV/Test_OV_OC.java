package projeto.TesteIntegraOV;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import projeto.Actions.ActionLoginOV;


public class Test_OV_OC {
	
	private WebDriver driver;
	private WebDriverWait wait;
	private ActionLoginOV actLogin;
	
    @BeforeClass
    public void LoginSistema() {
        
    	 System.setProperty("webdriver.chrome.driver", "C:/autodrivers/chromedriver.exe");

         // DESATIVA GERENCIAMENTO DE SENHAS
         Map<String, Object> prefs = new HashMap<>();
         prefs.put("credentials_enable_service",      false);
         prefs.put("profile.password_manager_enabled", false);
         prefs.put("profile.password_manager_leak_detection", false);

         ChromeOptions options = new ChromeOptions();
         options.setExperimentalOption("prefs", prefs);
         options.addArguments(
             "--disable-infobars",
             "--disable-features=PasswordManagerEnableLeakDetection"
         );

         driver = new ChromeDriver(options);
         driver.manage().window().maximize();
         wait   = new WebDriverWait(driver, Duration.ofSeconds(15));

         // 1) ABRE O SISTEMA
         driver.get("http://140.1.254.146:3030/portal2OV/faces/ovindex.jsp");

         // 2) ESPERA DUAS JANELAS APARECEREM
         wait.until(ExpectedConditions.numberOfWindowsToBe(2));

         // 3) TROCA DE JANELA 
         for (String h : driver.getWindowHandles()) {
             driver.switchTo().window(h);
             if (driver.getTitle().equalsIgnoreCase("ovctrl")) {
                 break;
             }
         }
         // 4)FECHA JANELA EM BRANCO
         Set<String> handles = driver.getWindowHandles();
         for (String h : handles) {
             driver.switchTo().window(h);
             if (driver.getTitle().isBlank()) {
                 driver.close();
                 break;
             }
         }
         // 5) GARANTE QUE ESTAMOS EM “ovctrl”
         for (String h : driver.getWindowHandles()) {
             driver.switchTo().window(h);
             if (driver.getTitle().equalsIgnoreCase("ovctrl")) {
                 break;
             }
         }
         
         // 6) INSTANCIA ACTIONS
         actLogin = new ActionLoginOV(driver);
         
     }
    
    @Test
    public void loginSistemaOV() {
    	actLogin.LoginSistemaOV(); // REALIZA LOGIN
		driver.switchTo().defaultContent();
		driver.switchTo().frame("main");
        actLogin.ContinuarLogin();     // SEGUE DENTRO DA APLICACAO
        System.out.println("AVANÇOU DO LOGIN ");
    }
    
    	
    }
