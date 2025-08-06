package projeto.Actions;

import org.openqa.selenium.WebDriver;

import projeto.Objects.ObjectLoginOV;

public class ActionLoginOV {
	
	static ObjectLoginOV objLogin;
	
	public ActionLoginOV(WebDriver driver) {
		objLogin = new ObjectLoginOV(driver);
	}
	
	public static void LoginSistemaOV() {
		objLogin.getUsuarioLogin().sendKeys("supervisor");
		objLogin.getSenhaLogin().sendKeys("supervisor");
		objLogin.getBtnLogin().click();
	}
	
	public static void ContinuarLogin() {
		objLogin.getBtnContinuarLogin().click();
	}
	
}
