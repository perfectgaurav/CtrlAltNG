package com.nagarro.driven.drivers;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class MobileDriverFactory {

    private static ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();

    public static AppiumDriver getDriver() {
        return driver.get();
    }

    public static void setDriver(String platformName) throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", platformName);

        if (platformName.equalsIgnoreCase("Android")) {
            caps.setCapability("deviceName", "Android Emulator");
            caps.setCapability("automationName", "UiAutomator2");
            caps.setCapability("appPackage", "com.example.app");
            caps.setCapability("appActivity", ".MainActivity");
            driver.set(new AndroidDriver(MobileService.getAppiumService(), caps));

        } else if (platformName.equalsIgnoreCase("iOS")) {
            caps.setCapability("deviceName", "iPhone 14");
            caps.setCapability("automationName", "XCUITest");
            caps.setCapability("bundleId", "com.example.iosapp");
            driver.set(new IOSDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps));
        }
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
