package io.tpalucki

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class KwBuilderTest {
    val kwBuilder = KwBuilder()

    @Test
    fun `should generate base`() {
        val generated = kwBuilder.generateBaseFor("KR1P", 579925)

        Assertions.assertEquals("KR1P/00579925", generated)
    }

    @Test
    fun `should append control number`() {
        val kwBase = "KR1P/00579925"
        val generationResult = kwBuilder.appendControlNumber(kwBase)

        Assertions.assertTrue(generationResult.isSuccess)
        Assertions.assertEquals("KR1P/00579925/4", generationResult.getOrThrow())
    }
}
