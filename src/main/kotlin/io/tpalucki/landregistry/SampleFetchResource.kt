package io.tpalucki.landregistry

import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.MediaType

@Path("/samples")
class SampleFetchResource(
    private val fetchingService: FetchingService,
) {
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    fun triggerSamples() = fetchingService.runSampleFetches()
}
