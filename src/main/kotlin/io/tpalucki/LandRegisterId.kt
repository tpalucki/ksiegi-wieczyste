package io.tpalucki

data class LandRegisterId(
    val areaCode: AreaCode,
    val landNumber: LandNumber,
    val controlCode: ControlCode,
)

data class AreaCode(
    val value: String,
) {
    init {
        require(value.length == 4) { "AreaCode must have exactly 4 characters." }
    }
}

data class LandNumber(
    private val value: String,
) {
    val formattedValue: String

    init {
        require(value.all { it.isDigit() }) { "LandNumber must contain only digits." }
        require(value.length <= 8) { "Land registry number has must have max " }
        formattedValue = value.padStart(8, '0')
    }
}

data class ControlCode(
    val code: Int,
) {
    init {
        require(code in 0..9) { "Control number has to be in range 1..10" }
    }
}
