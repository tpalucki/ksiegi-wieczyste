package io.tpalucki.driver

import jakarta.annotation.PreDestroy
import jakarta.inject.Singleton
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import java.time.Duration

@Singleton
class ChromeDriverProvider : DriverProvider {
    private val driver: WebDriver =
        ChromeDriver(
            ChromeOptions().apply {
                addArguments("--start-maximized")
                addArguments("--remote-allow-origins=*")
                // .addArguments("--headless") // Opcjonalnie: Uruchom w trybie headless (bez okna przeglądarki)
                // .addArguments(
                // "user-agent=Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36",
                // )
            },
        ).also { it.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)) }

    override fun getDriver(): WebDriver = driver

    @PreDestroy
    fun cleanup() {
        // Close the browser (event after exception)
        driver.close()
        driver.quit()
    }
}
