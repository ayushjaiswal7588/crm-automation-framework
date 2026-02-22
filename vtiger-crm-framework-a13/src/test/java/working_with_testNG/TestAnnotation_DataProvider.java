package working_with_testNG;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestAnnotation_DataProvider {
	@Test(dataProvider = "getData")
	public void dataprovider(String un, String pass) {
		WebDriver driver = new ChromeDriver();

		Actions action = new Actions(driver);

		driver.get("https://www.facebook.com/");
		action.sendKeys(un + Keys.TAB + pass).build().perform();

		driver.quit();
	}

	@DataProvider
	public String[][] getData() {
		String[][] credentials = new String[10][2];
		credentials[0][0] = "404_NotFound";
		credentials[0][1] = "StillSearching";

		credentials[1][0] = "BugHunter69";
		credentials[1][1] = "ItsNotABug";

		credentials[2][0] = "QA_Life";
		credentials[2][1] = "WorksOnMyMachine";

		credentials[3][0] = "CommitMaster";
		credentials[3][1] = "ForgotSemicolon";

		credentials[4][0] = "SeleniumKing";
		credentials[4][1] = "WaitTillVisible";

		credentials[5][0] = "StackOverflowed";
		credentials[5][1] = "CopyPastePro";

		credentials[6][0] = "MrAutomation";
		credentials[6][1] = "TestFailSuccess";

		credentials[7][0] = "CodeNinja";
		credentials[7][1] = "DebugAt2AM";

		credentials[8][0] = "GitPushOrCry";
		credentials[8][1] = "MergeConflict";

		credentials[9][0] = "HelloWorldDev";
		credentials[9][1] = "WhyIsItFailing";
		return credentials;
	}
}
