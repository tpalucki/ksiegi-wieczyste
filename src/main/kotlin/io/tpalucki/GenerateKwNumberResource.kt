package io.tpalucki

import jakarta.inject.Inject
import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.MediaType

@Path("/kw/generate")
class GenerateKwNumberResource(
    @Inject private val kwBuilder: KwBuilder,
) {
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
