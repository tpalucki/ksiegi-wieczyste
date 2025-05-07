package io.tpalucki

import it.skrape.core.htmlDocument
import it.skrape.fetcher.BrowserFetcher
import it.skrape.fetcher.response
import it.skrape.fetcher.skrape

fun main() {
    //    KR1P/00579925/4
    val kodWydzialu = "KR1P"
    val numerKW = "00579925"
    val cyfraKontrolna = "4"

    wyslijFormularzKW(kodWydzialu, numerKW, cyfraKontrolna)
}

fun wyslijFormularzKW(
    kodWydzialu: String,
    numerKW: String,
    cyfraKontrolna: String,
) {
    val urlLogowania = "https://przegladarka-ekw.ms.gov.pl/eukw_prz/KsiegiWieczyste/wyszukiwanieKW"
    val urlWyslaniaFormularza = "https://przegladarka-ekw.ms.gov.pl/eukw_prz/KsiegiWieczyste/wyszukiwanieKW"

    val result =
        skrape(BrowserFetcher) {
            request {
                url = urlLogowania
                method = it.skrape.fetcher.Method.GET
            }
            response {
                // Przetwórz odpowiedź ze strony logowania (np. zapisz ciasteczka, jeśli to konieczne)
                println("Pobrano stronę logowania. Kod statusu: ${responseStatus.code}")
                htmlDocument {
                    // Tutaj możesz wyciągnąć jakieś dane ze strony logowania, jeśli potrzebujesz
                    //  np. token CSRF, jeśli jest używany. W tym przypadku pomijamy to.
                }

                skrape(BrowserFetcher) {
                    request {
                        url = urlWyslaniaFormularza
                        method = it.skrape.fetcher.Method.POST
                        body {
                            form {
                                "kodEci" to kodWydzialu
                                "numerKw" to numerKW
                                "cyfraKontrolna" to cyfraKontrolna
                                "wyszukaj" to "Submit"
                            }
                        }
                    }
                    response {
                        if (responseStatus.code == 200) {
                            println("Formularz KW został wysłany pomyślnie.")
                            println("Strona: $responseBody")
                            htmlDocument {
                                val trescElement = findFirst("#tresc") // Przykład wyciągnięcia danych
                                if (trescElement != null) {
                                    println("Zawartość strony:")
                                    println(trescElement.text)
                                } else {
                                    println("Nie znaleziono elementu o id 'tresc'.")
                                }
                            }
                        } else {
                            println("Błąd podczas wysyłania formularza KW. Kod statusu: ${responseStatus.code}")
                        }
                    }
                }
            }
        }
}
