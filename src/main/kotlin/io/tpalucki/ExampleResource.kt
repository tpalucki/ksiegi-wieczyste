package io.tpalucki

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
class LocationsResource {
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    fun getLocations() =
        listOf(
            "KR1P",
        )
}

// TODO kody dostepne na https://isap.sejm.gov.pl/isap.nsf/download.xsp/WDU20200002249/O/D20202249.pdf
