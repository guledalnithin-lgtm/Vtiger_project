package contacts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericutility.BaseClass;
import genericutility.ListenerUtility;
import objectrepository.ContactsPage;
import objectrepository.HomePage;

@Listeners(ListenerUtility.class)
public class TC_VT_002_Test extends BaseClass{
	@Test
	public void createContact() throws IOException {
		HomePage hp=new HomePage(driver);
		hp.getContactsLink().click();
		
		ContactsPage cp=new ContactsPage(driver);
		cp.getCreateButton().click();
		cp.getLastNameTextField().sendKeys(eutil.getStringDataFromExcel("Contacts", 1, 0));
		cp.getSaveButton().click();
		Assert.assertTrue(cp.getHeaderText().isDisplayed(),"Contact is not created");
		test.log(Status.PASS, "Contact is  created");
	}

}
