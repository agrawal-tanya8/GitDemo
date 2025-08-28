package SwagLabsTest.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import SwagLabsTest.PageObjects.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	// global variable - driver
	public static WebDriver driver;
	public LoginPage loginPage;

	public WebDriver driverInitialization() throws IOException {

		// properties class

		Properties prop = new Properties();
		// path before src we can use dynamically from the local system
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "//src//main//java//SwagLabsTest//Resources//GlobalData.properties");
		prop.load(fis);

		String browserName = System.getProperty("browser") != null ? System.getProperty("browser")
				: prop.getProperty("browser");
		// this will search in terminal if browser is not null,, then will execute 1st command i.e take browser from terminal
		// but if browser is null then it will execute 2nd command i.e take browser from global.properties file
		// String browserName = prop.getProperty("browser");

		// intialize chrome driver

		if (browserName.contains("chrome")) {
			ChromeOptions options = new ChromeOptions();
			WebDriverManager.chromedriver().setup();
			if(browserName.contains("headless"))
			{
			options.addArguments("headless");
			}
			driver = new ChromeDriver(options);
			driver.manage().window().setSize(new Dimension(1440, 900));  //full screen

		}

		else if (browserName.equalsIgnoreCase("firefox")) {
			// geckodriver
			System.setProperty("webdriver.gecko.driver", "/Users/shivam/Desktop/geckodriver");
			driver= new FirefoxDriver();
			
		} 
		
		else if (browserName.equalsIgnoreCase("edge")) {
			// edge

			System.setProperty("webdriver.edge.driver", "edge");
			// WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();

		}

		// these two lines are common in all type of drivers
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
	}

	// Method to read data from json file
	public List<HashMap<String, String>> getJsonData(String filePath) throws IOException {
		// read json to string
		String jsonContent = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);

		// String to hashmap --> Jackson databind
		ObjectMapper mapper = new ObjectMapper();

		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {

				});

		return data;
	}

	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
		if (driver == null) {
			System.out.println("Driver is null, screenshot not captured for test: " + testCaseName);
			return null;
		}
		// Object
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);

		String path = System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";

		File destination = new File(path);

		// Store the SS in the local workspace
		FileUtils.copyFile(source, destination); // here we need to pass the parameters as File Object

		return path;
		// return destination.getAbsolutePath();

	}

	@BeforeMethod(alwaysRun = true)
	public LoginPage launchApplication() throws IOException

	{
		driver = driverInitialization();
		loginPage = new LoginPage(driver); // LoginPage intialized globally
		loginPage.loginURL();
		return loginPage;
	}

	@AfterMethod(alwaysRun = true)
	public void Teardown() {
		driver.close();
	}

}
