package io.tpalucki

import it.skrape.core.htmlDocument
import it.skrape.fetcher.BrowserFetcher
import it.skrape.fetcher.response
import it.skrape.fetcher.skrape

// fun main() {
// //    KR1P/00579925/4
//    val kodWydzialu = "KR1P"
//    val numerKW = "00579925"
//    val cyfraKontrolna = "4"
//
//    wyslijFormularzKW(kodWydzialu, numerKW, cyfraKontrolna)
// }

fun wyslijFormularzKW(
    kodWydzialu: String,
    numerKW: String,
    cyfraKontrolna: String,
) {
    val kwUrl = "https://przegladarka-ekw.ms.gov.pl/eukw_prz/KsiegiWieczyste/wyszukiwanieKW"

    val result =
        skrape(BrowserFetcher) {
            request {
                url = kwUrl
                method = it.skrape.fetcher.Method.POST
                headers =
                    mapOf(
//                        "User-Agent" to customUserAgent,
                    )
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
                    println("Formularz został wysłany pomyślnie.")
                    // Tutaj możesz przetwarzać odpowiedź HTML
                    htmlDocument {
                        println("Document: $document")
                        val trescElement = findFirst("#content-wrapper")
                        if (trescElement != null) {
                            println("Zawartość strony:")
                            println(trescElement.text)
                        } else {
                            println("Nie znaleziono elementu o id 'tresc'.")
                        }
                    }
                } else {
                    println("Wystąpił błąd podczas wysyłania formularza. Kod statusu: ${responseStatus.code}")
                }
            }
        }
}
