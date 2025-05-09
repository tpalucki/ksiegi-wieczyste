import io.tpalucki.KwBuilder
import org.openqa.selenium.By
import org.openqa.selenium.Cookie
import org.openqa.selenium.Keys
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import java.time.Duration

fun main() {
//    KR1P/00579925/4
    val kodWydzialu = "KR1P"
    val numerKW = "00579925"
    val cyfraKontrolna = "4"

//    wyszukajKW(kodWydzialu, numerKW, cyfraKontrolna)

//    val numerKw2 = "00579926"
//    val cyfraKontrolna2 = "1"
//    wyszukajKW(kodWydzialu, numerKw2, cyfraKontrolna2)

//    val numerKw3 = "00000001"
//    val cyfraKontrolna3 = "2"
//    wyszukajKW(kodWydzialu, numerKw3, cyfraKontrolna3)

    val numerKw4 = "00000002"
    val cyfraKontrolna4 = KwBuilder().getControlNumber("$kodWydzialu/$numerKw4").getOrThrow()
    wyszukajKW(kodWydzialu, numerKw4, cyfraKontrolna4)
}

fun wyszukajKW(
    kodWydzialu: String,
    numerKW: String,
    cyfraKontrolna: String,
) {
    System.setProperty("webdriver.chrome.driver", "/opt/homebrew/bin/chromedriver") // Zaktualizuj ścieżkę

    val options = ChromeOptions()
    options.addArguments("--start-maximized") // Opcjonalnie: Uruchom przeglądarkę na pełnym ekranie
    options.addArguments("--remote-allow-origins=*") // Opcjonalnie: Uruchom przeglądarkę na pełnym ekranie
//    options.addArguments("--headless") // Opcjonalnie: Uruchom w trybie headless (bez okna przeglądarki)
//    options.addArguments(
//        "user-agent=Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36",
//    )

    val driver: WebDriver = ChromeDriver(options)
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5))

    try {
        driver.get("https://przegladarka-ekw.ms.gov.pl/eukw_prz/KsiegiWieczyste/wyszukiwanieKW")
        println("Strona załadowana")

        // Znajdź pola formularza i wprowadź dane
        val kodWydzialuInput = driver.findElement(By.id("kodWydzialuInput"))
        kodWydzialuInput.sendKeys(kodWydzialu, Keys.ENTER)

        val numerKsiegiWieczystejInput = driver.findElement(By.id("numerKsiegiWieczystej"))
        numerKsiegiWieczystejInput.sendKeys(numerKW)

        val cyfraKontrolnaInput = driver.findElement(By.id("cyfraKontrolna"))
        cyfraKontrolnaInput.sendKeys(cyfraKontrolna)

        // Znajdź i kliknij przycisk "Wyszukaj" (możliwe, że będziesz musiał dostosować selektor)
//        val wyszukajButton = driver.findElement(By.xpath("//input[@value='Wyszukaj']")) // Przykładowy XPath
        val wyszukajButton = driver.findElement(By.xpath("//*[@id=\"wyszukaj\"]")) // Przykładowy XPath
        wyszukajButton.click()

        // Poczekaj na załadowanie wyników (możesz potrzebować bardziej zaawansowanego czekania)
        Thread.sleep(2) // Proste czekanie, *NIEZALECANE* - użyj WebDriverWait z ExpectedCondition
//        val wait = WebDriverWait(driver, Duration.ofSeconds(10))
//        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"content-wrapper\"]")))

        println("XXX Received")
        val numerKsiegi = driver.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[3]/div[1]/div[2]/div"))
        println("Numer ksiegi: ${numerKsiegi.text}")

        val typKsiegi = driver.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[3]/div[2]/div[2]/div"))
        println("Typ ksiegi: ${typKsiegi.text}")

        val dataZapisaniaKsiegi =
            driver.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[3]/div[4]/div[2]/div"))
        println("Data zapisania: ${dataZapisaniaKsiegi.text}")

        val dataZamknieciaKsiegi =
            driver.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[3]/div[5]/div[2]/div"))
        println("Data zamknięcia: ${dataZamknieciaKsiegi.text}")

//        val polozenie = driver.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[3]/div[6]/div[2]/div/p[1]"))
//        println("Położenie - cz. 1: ${polozenie.text}")

//        val polozenie2 = driver.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div/div[3]/div[6]/div[2]/div/p[2]"))
//        println("Położenie - cz. 2: ${polozenie2.text}")

        // todo sprawdzic polozenia
        // *[@id="content-wrapper"]/div/div[3]/div[6]/div[2]/div/p[position() >= 1 and position() <= 5]
        val polozenia =
            driver.findElements(By.xpath("//*[@id=\"content-wrapper\"]/div/div[3]/div[6]/div[2]/div/p[position() >= 1]"))
        for (polozenie in polozenia) {
            println("Położenie: ${polozenie.text}")
        }

        val wlasciciele =
            driver.findElements(By.xpath("//*[@id=\"content-wrapper\"]/div/div[3]/div[7]/div[2]/div/p[position() >= 1]"))
//        println("Właściciel: ${wlasciciel.text}")
        for (wlasciciel in wlasciciele) {
            println("Właściciel: ${wlasciciel.text}")
        }

        // TODO Zapisz ciasteczka
//        val cookies = driver.manage().cookies.print()
    } catch (e: Exception) {
        println("Wystąpił błąd: ${e.message}")
    } finally {
        // Zamknij przeglądarkę po zakończeniu (nawet jeśli wystąpił wyjątek)
        driver.close()
        driver.quit()
    }
}

private fun Set<Cookie>.print(): Set<Cookie> {
    println("Cookies:")
    for (cookie in this) {
        println("${cookie.name}: ${cookie.value}")
    }
    return this
}
