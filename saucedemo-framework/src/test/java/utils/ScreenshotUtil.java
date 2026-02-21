package utils;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {
	
	public static String Capture(WebDriver driver, String testName) {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		   String fileName = "screenshots/" +
	                testName + "_" +
	                LocalDateTime.now()
	                  .toString()
	                  .replace(":", "-") + ".png";
		   File dest = new File(fileName);
		   try {
	            FileUtils.copyFile(src, dest);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        return fileName;
	}
	
	

}
