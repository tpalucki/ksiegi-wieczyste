package io.tpalucki

import jakarta.inject.Inject
import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.MediaType

@Path("/hello")
class ExampleResource {
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    fun hello() = "Hello from Quarkus REST"
}

@Path("/kw/locations")
class LocationsResource(
    @Inject private val kwBuilder: KwBuilder,
) {
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    fun getLocations() =
        listOf(
            "KR1P",
        )

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    fun generateKwNumber(): String {
        // KR1P / 00579925 / 4
        val code = "KR1P"
        val number = 579925

        return kwBuilder
            .generateBaseFor(code, number)
            .let { base -> kwBuilder.appendControlNumber(base) }
            .getOrThrow()
    }
}

// TODO kody dostepne na https://isap.sejm.gov.pl/isap.nsf/download.xsp/WDU20200002249/O/D20202249.pdf
