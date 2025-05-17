import io.github.oshai.kotlinlogging.KotlinLogging
import io.tpalucki.driver.DriverProvider
import io.tpalucki.landregistry.*
import jakarta.inject.Singleton
import org.openqa.selenium.By
import org.openqa.selenium.Keys

private val logger = KotlinLogging.logger {}

@Singleton
class SeleniumFetcher(
    private val driverProvider: DriverProvider,
) {
    fun fetch(
        departmentCode: String,
        registryNumber: String,
        controlNumber: String,
    ): LandRegistryLookup? {
        val driver = driverProvider.getDriver()
        try {
            driver.get("https://przegladarka-ekw.ms.gov.pl/eukw_prz/KsiegiWieczyste/wyszukiwanieKW")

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
//            driver.close()
//            driver.quit()
        }
        return null
    }
}
