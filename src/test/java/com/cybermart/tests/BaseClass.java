package com.cybermart.tests;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.time.Duration;
import java.util.Collection;
import java.util.Random;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.googlecode.fightinglayoutbugs.FightingLayoutBugs;
import com.googlecode.fightinglayoutbugs.LayoutBug;
import com.googlecode.fightinglayoutbugs.WebPage;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	protected static WebDriver driver;
	String browser = "chrome";
	String baseURL = "https://next.cybermart.com/";

	private static JavascriptExecutor jsExecutor;

	@BeforeClass
	// @Parameters("browser")
	public void setup() {

		try {

			if (browser.equalsIgnoreCase("chrome")) {
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
				driver.get(baseURL);
				driver.manage().window().maximize();
			} else if (browser.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
				driver.get(baseURL);
				driver.manage().window().maximize();
			} else if (browser.equalsIgnoreCase("safari")) {
				driver = new SafariDriver();
				driver.get(baseURL);
				driver.manage().window().maximize();
			}

			jsExecutor = (JavascriptExecutor) driver;

		} catch (Exception e) {

			System.out.println("Cause is: " + e.getCause());
			System.out.println("Message is: " + e.getMessage());
			e.printStackTrace();

		}

	}

	public void elementsInitializer() {

		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 5), this);

	}

	public boolean jsPageLoadingStatus() {

		boolean pageStatus = jsExecutor.executeScript("return document.readyState").equals("complete");

		if (!pageStatus) {
			for (int i = 0; i < 5; i++) {
				try {
					Thread.sleep(1000);
					pageStatus = jsExecutor.executeScript("return document.readyState").equals("complete");
					if (pageStatus) {
						return pageStatus;
					}
				} catch (InterruptedException e) {
					System.out.println("Page has not Loaded!");
				}
			}
		}

		return pageStatus;

	}

	public void jsPageScroller(WebElement element) {

		jsExecutor.executeScript("arguments[0].scrollIntoView()", element);

	}

	public void jsElementClicker(WebElement element) {

		jsExecutor.executeScript("arguments[0].click()", element);

	}

	public void jsClear(WebElement element) {

		jsExecutor.executeScript("arguments[0].value = ''", element);

	}

	public void clearFieldData(WebElement element) {

		element.sendKeys(Keys.SHIFT, Keys.ARROW_UP);
		element.sendKeys(Keys.DELETE);

	}

	public void clearPhoneFieldData(WebElement element) {

		element.sendKeys(Keys.SHIFT, Keys.ARROW_UP);
		element.sendKeys(Keys.SHIFT, Keys.ARROW_RIGHT);
		element.sendKeys(Keys.SHIFT, Keys.ARROW_RIGHT);
		element.sendKeys(Keys.SHIFT, Keys.ARROW_RIGHT);
		element.sendKeys(Keys.DELETE);

	}

	public int[] getMinMaxCharacterLength(WebElement element) {

		int[] charLength = new int[2];

		String minLength = element.getAttribute("minlength");
		System.out.println("Minimum character length is: " + minLength);
		charLength[0] = Integer.parseInt(minLength);

		String maxLength = element.getAttribute("maxlength");
		System.out.println("Maximum character length is: " + maxLength);
		charLength[1] = Integer.parseInt(maxLength);
		return charLength;

	}

	public String copyFiedData(WebElement element) {

		String copiedText = "";

		Toolkit toolkit = Toolkit.getDefaultToolkit();
		Clipboard clipboard = toolkit.getSystemClipboard();

		StringSelection stringSelection = new StringSelection(copiedText);
		clipboard.setContents(stringSelection, null);

		element.sendKeys(Keys.COMMAND, "a");
		element.sendKeys(Keys.COMMAND, "c");

		try {

			copiedText = (String) clipboard.getData(DataFlavor.stringFlavor);

		} catch (UnsupportedFlavorException | IOException e) {

			e.printStackTrace();

		}

		return copiedText;

	}

	public WebDriverWait myWait(Duration timeoutInSeconds) {

		WebDriverWait wait = new WebDriverWait(driver, timeoutInSeconds);
		return wait;

	}

	public String randomNumberGenerator() {

		// create a string of all digits
		String digits = "1234567890";

		// create random string builder
		StringBuilder stringBuilder = new StringBuilder();

		// create object of the Random class
		Random random = new Random();

		// specify the length of the number
		int length = 10;

		for (int i = 0; i < length; i++) {

			// generate random index number
			int index = random.nextInt(digits.length());

			// get digit specified by index from digits string
			char randomDigit = digits.charAt(index);

			// append the digit to string builder
			stringBuilder.append(randomDigit);

		}

		String randomNumber = stringBuilder.toString();
		return randomNumber;

	}

	public String randomStringGenerator() {

		// create a string of all characters
		String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + "abcdefghijklmnopqrstuvwxyz";

		// create random string builder
		StringBuilder stringBuilder = new StringBuilder();

		// create an object of Random class
		Random random = new Random();

		// specify length of random string
		int length = 10;

		for (int i = 0; i < length; i++) {

			// generate random index number
			int index = random.nextInt(alphabet.length());

			// get character specified by index from the string
			char randomChar = alphabet.charAt(index);

			// append the character to string builder
			stringBuilder.append(randomChar);
		}

		String randomString = stringBuilder.toString();
		return randomString;

	}

	public int findPageLayoutBugs() {

		WebPage webPage = new WebPage(driver);
		FightingLayoutBugs flb = new FightingLayoutBugs();
		final Collection<LayoutBug> layoutBugs = flb.findLayoutBugsIn(webPage);
		System.out.println("Found " + layoutBugs.size() + " layout bug(s).");
		for (LayoutBug bug : layoutBugs) {
			System.out.println(bug);
		}
		return layoutBugs.size();

	}

	public boolean isWebElementDisplayed(WebElement element) {

		try {
			element.isDisplayed();
			return true;
		} catch (NoSuchElementException e) {

			e.printStackTrace();
			return false;

		}

	}

	@AfterClass
	public void tearDown() {
		driver.quit();
	}

}
