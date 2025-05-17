package io.tpalucki.driver

import org.openqa.selenium.WebDriver

interface DriverProvider {
    fun getDriver(): WebDriver
}
