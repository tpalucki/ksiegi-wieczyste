package io.tpalucki.landregistry

import SeleniumFetcher
import io.tpalucki.KwBuilder
import io.tpalucki.landregistry.model.LandRegistryLookup
import jakarta.inject.Singleton

@Singleton
data class FetchingService(
    private val fetchLandRegistry: SeleniumFetcher,
) {
    // TODO replace with proper returned object
    fun runSampleFetches(): List<LandRegistryLookup> {
        val code = "KR1P"
        val result1 = fetchLandRegistry.fetch(code, "00579925", "4")
        val result2 = fetchLandRegistry.fetch(code, "00579926", "1")
        val result3 = fetchLandRegistry.fetch(code, "00000001", "2")

        val numerKw4 = "00000002"
        val cyfraKontrolna4 = KwBuilder().getControlNumber("$code/$numerKw4").getOrThrow()
        val result4 = fetchLandRegistry.fetch(code, numerKw4, cyfraKontrolna4)

        return listOfNotNull(
            result1,
            result2,
            result3,
            result4,
        )
    }
}
