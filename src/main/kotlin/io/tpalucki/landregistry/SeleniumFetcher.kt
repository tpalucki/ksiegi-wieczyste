import io.github.oshai.kotlinlogging.KotlinLogging
import io.tpalucki.landregistry.*
import jakarta.inject.Singleton
import org.openqa.selenium.By
import org.openqa.selenium.Keys
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import java.time.Duration

private val logger = KotlinLogging.logger {}

@Singleton
class SeleniumFetcher {
    fun fetch(
        departmentCode: String,
        registryNumber: String,
        controlNumber: String,
    ): LandRegistryLookup? {
        System.setProperty("webdriver.chrome.driver", "/opt/homebrew/bin/chromedriver") // Zaktualizuj ścieżkę

        val options = ChromeOptions()
        options.addArguments("--start-maximized") // Opcjonalnie: Uruchom przeglądarkę na pełnym ekranie
        options.addArguments("--remote-allow-origins=*") // Opcjonalnie: Uruchom przeglądarkę na pełnym ekranie
        // options.addArguments("--headless") // Opcjonalnie: Uruchom w trybie headless (bez okna przeglądarki)
        // options.addArguments(
        //     "user-agent=Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36",
        // )

        val driver: WebDriver = ChromeDriver(options)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5))

        try {
            driver.get("https://przegladarka-ekw.ms.gov.pl/eukw_prz/KsiegiWieczyste/wyszukiwanieKW")
            logger.info { "Page loaded" }

            val departmentCodeInput = driver.findElement(By.id("kodWydzialuInput"))
            departmentCodeInput.sendKeys(departmentCode, Keys.ENTER)

            val registryNumberInput = driver.findElement(By.id("numerKsiegiWieczystej"))
            registryNumberInput.sendKeys(registryNumber)

            val controlCodeInput = driver.findElement(By.id("cyfraKontrolna"))
            controlCodeInput.sendKeys(controlNumber)

            val searchButton = driver.findElement(By.xpath("//*[@id=\"wyszukaj\"]"))
            searchButton.click()

            // waith for loading
            Thread.sleep(50) // Proste czekanie, *NIEZALECANE* - użyj WebDriverWait z ExpectedCondition
            // val wait = WebDriverWait(driver, Duration.ofSeconds(10))
            // wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"content-wrapper\"]")))

            val scrapedRegistryNumber =
                driver.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[3]/div[1]/div[2]/div"))
            val registryType = driver.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[3]/div[2]/div[2]/div"))
            val registryWriteTimestamp =
                driver.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[3]/div[4]/div[2]/div"))
            val registryCloseTimestamp =
                driver.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[3]/div[5]/div[2]/div"))
            val locations =
                driver.findElements(By.xpath("//*[@id=\"content-wrapper\"]/div/div[3]/div[6]/div[2]/div/p[position() >= 1]"))
            val owners =
                driver.findElements(By.xpath("//*[@id=\"content-wrapper\"]/div/div[3]/div[7]/div[2]/div/p[position() >= 1]"))
            return LandRegistryLookup(
                identifier =
                    LandRegisterId(
                        departmentCode = DepartmentCode(departmentCode),
                        registryNumber = RegistryNumber(registryNumber),
                        controlCode = ControlCode(controlNumber.toInt()),
                    ),
                registryNumber = scrapedRegistryNumber.text,
                registryType = registryType.text,
                registryWriteTimestamp = registryWriteTimestamp.text,
                registryCloseTimestamp = registryCloseTimestamp.text,
                locations = locations.map { it.text },
                owners = owners.map { it.text },
            )
        } catch (e: Exception) {
            logger.warn { "Error while scraping: ${e.message}" }
        } finally {
            // Close the browser (event after exception)
            driver.close()
            driver.quit()
        }
        return null
    }
}
