package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationsPage {
	
	@FindBy(xpath = "//img[@title='Create Organization...']")
	private WebElement createButton;
	
	@FindBy(xpath = "//input[@name='accountname']")
	private WebElement organizatioNameTextField;
	
	@FindBy(xpath = "//input[contains(@value,'Save')]")
	private WebElement saveButton;
	
	public OrganizationsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getCreateButton() {
		return createButton;
	}

	public WebElement getOrganizatioNameTextField() {
		return organizatioNameTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}
	
	

}
