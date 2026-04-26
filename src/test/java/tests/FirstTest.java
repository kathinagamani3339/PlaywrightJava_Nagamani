package tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import base.BaseTest;

public class FirstTest extends BaseTest {

	@Test
	public void verifyTitle() {

		page.navigate("https://www.google.com/ncr");

		if (page.locator("button:has-text('Accept all')").count() > 0) {
		    page.locator("button:has-text('Accept all')").click();
		}

		System.out.println(page.title());

	}

//	public static void main(String ar[]) {
//
//		try (Playwright playwright = Playwright.create()) {
//			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
//			Page page = browser.newPage();
//			page.navigate("http://google.com");
//			System.out.println("the page title is : " + page.title());
//			browser.close();
//
//		}
//	}

}
