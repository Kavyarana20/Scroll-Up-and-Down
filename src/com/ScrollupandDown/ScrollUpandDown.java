package com.ScrollupandDown;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import Utility.Helper;
public class ScrollUpandDown {
		public WebDriver driver;
		String url="https://jqueryui.com/draggable/";
		@Test
		public void Test() throws Exception {
			driver =Helper.startBrowser("Chrome");
			driver.get(url);
			((JavascriptExecutor)driver).executeScript("scroll(0,1200)");
			Thread.sleep(6000);
			((JavascriptExecutor)driver).executeScript("window.scrollBy(0,-1000)"," ");
		}
}