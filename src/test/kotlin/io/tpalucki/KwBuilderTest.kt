package io.tpalucki

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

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

    @ParameterizedTest
    @MethodSource("testData")
    fun `should generate control number`(
        base: String,
        expectedControlNumber: String,
    ) {
        val controlNumber = kwBuilder.getControlNumber(base).getOrNull()

        Assertions.assertEquals(expectedControlNumber, controlNumber)
    }

    companion object {
        @JvmStatic
        fun testData(): Stream<Arguments> =
            Stream.of(
                Arguments.of("KR1P/00579925", "4"),
                Arguments.of("KR1P/00579926", "1"),
                Arguments.of("KR1P/00000001", "2"),
            )
    }
}
