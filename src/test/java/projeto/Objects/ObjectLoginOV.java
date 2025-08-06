package projeto.Objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ObjectLoginOV {
	
	private WebDriver driver;
	
	//LOGIN
	@FindBy(id="frmcaindex:NOME_USUARIO")
	private WebElement usuarioLogin;
	@FindBy(id="frmcaindex:SENHA_ATUAL")
	private WebElement senhaLogin;
	@FindBy(id="frmcaindex:btnOk")
	private WebElement btnLogin;
	
	//ABA DEPOIS DO LOGIN
	@FindBy(name="page:frmSideMenu:_id44")
	private WebElement btnContinuarLogin;

	public ObjectLoginOV(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public WebElement getUsuarioLogin() {
		return usuarioLogin;
	}

	public void setUsuarioLogin(WebElement usuarioLogin) {
		this.usuarioLogin = usuarioLogin;
	}

	public WebElement getSenhaLogin() {
		return senhaLogin;
	}

	public void setSenhaLogin(WebElement senhaLogin) {
		this.senhaLogin = senhaLogin;
	}

	public WebElement getBtnLogin() {
		return btnLogin;
	}

	public void setBtnLogin(WebElement btnLogin) {
		this.btnLogin = btnLogin;
	}

	public WebElement getBtnContinuarLogin() {
		return btnContinuarLogin;
	}

	public void setBtnContinuarLogin(WebElement btnContinuarLogin) {
		this.btnContinuarLogin = btnContinuarLogin;
	}

}
