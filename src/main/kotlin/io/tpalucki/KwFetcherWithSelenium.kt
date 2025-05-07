import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import java.util.concurrent.TimeUnit

fun wyszukajKW(
    kodWydzialu: String,
    numerKW: String,
    cyfraKontrolna: String,
) {
    // Ustaw ścieżkę do chromedriver.exe dla macOS.  Upewnij się, że masz odpowiednią wersję
    // chromedrivera dla Twojej wersji Chrome.  Możesz pobrać stąd:
    // https://chromedriver.chromium.org/downloads
    System.setProperty("webdriver.chrome.driver", "/opt/homebrew/bin/chromedriver") // Zaktualizuj ścieżkę

    // Opcje przeglądarki Chrome
    val options = ChromeOptions()
    options.addArguments("--start-maximized") // Opcjonalnie: Uruchom przeglądarkę na pełnym ekranie
    // options.addArguments("--headless")  // Opcjonalnie: Uruchom w trybie headless (bez okna przeglądarki)

    // Ustawienia eksperymentalne
//    val capabilities = DesiredCapabilities.chrome()
//    capabilities.setCapability("acceptInsecureCerts", true) // akceptacja certyfikatów

    // Inicjalizacja ChromeDriver z opcjami
    val driver: WebDriver = ChromeDriver(options)

    // Ustawienie implicit wait.  Selenium będzie czekać na pojawienie się
    // elementów przez określony czas przed rzuceniem wyjątku.
    driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS)

    try {
        // Otwórz stronę
        driver.get("https://przegladarka-ekw.ms.gov.pl/eukw_prz/KsiegiWieczyste/wyszukiwanieKW")

        // Znajdź pola formularza i wprowadź dane
        val kodWydzialuInput = driver.findElement(By.id("kodWydzialuInput"))
        kodWydzialuInput.sendKeys(kodWydzialu)

        val numerKsiegiWieczystejInput = driver.findElement(By.id("numerKsiegiWieczystejInput"))
        numerKsiegiWieczystejInput.sendKeys(numerKW)

        val cyfraKontrolnaInput = driver.findElement(By.id("cyfraKontrolnaInput"))
        cyfraKontrolnaInput.sendKeys(cyfraKontrolna)

        // Znajdź i kliknij przycisk "Wyszukaj" (możliwe, że będziesz musiał dostosować selektor)
//        val wyszukajButton = driver.findElement(By.xpath("//input[@value='Wyszukaj']")) // Przykładowy XPath
        val wyszukajButton = driver.findElement(By.xpath("//*[@id=\"wyszukaj\"]")) // Przykładowy XPath
        wyszukajButton.click()

        // Poczekaj na załadowanie wyników (możesz potrzebować bardziej zaawansowanego czekania)
        Thread.sleep(5000) // Proste czekanie, *NIEZALECANE* - użyj WebDriverWait z ExpectedCondition

        println("XXX Received")
        println("XXX Page source: ${driver.pageSource}")
        // Pobierz dane z wynikowej strony.  To jest tylko przykład.  Musisz
        // dostosować selektory do konkretnej struktury HTML strony wynikowej.
        val tytulDzialu1 = driver.findElement(By.xpath("//h2[contains(text(),'Dział I-O')]"))
        println("Tytuł Działu I-O: ${tytulDzialu1.text}")

        // val wynik = driver.findElement(By.id("wynikWyszukiwania"))  //To jest bardzo ogólne i prawdopodobnie nie zadziała
        // println("Wynik wyszukiwania: ${wynik.text}")

        // Zapisz ciasteczka
        val cookies = driver.manage().cookies
        println("Ciasteczka:")
        for (cookie in cookies) {
            println("${cookie.name}: ${cookie.value}")
        }
    } catch (e: Exception) {
        println("Wystąpił błąd: ${e.message}")
    } finally {
        // Zamknij przeglądarkę po zakończeniu (nawet jeśli wystąpił wyjątek)
        driver.quit()
    }
}

fun main() {
//    KR1P/00579925/4
    val kodWydzialu = "KR1P"
    val numerKW = "00579925"
    val cyfraKontrolna = "4"

    wyszukajKW(kodWydzialu, numerKW, cyfraKontrolna)
}
