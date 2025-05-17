package io.tpalucki.landregistry.model

data class LandRegisterId(
    val departmentCode: DepartmentCode,
    val registryNumber: RegistryNumber,
    val controlCode: ControlCode,
)

data class Department(
    val code: DepartmentCode,
    val name: String,
) {
    init {
        require(code.length == 4) { "AreaCode must have exactly 4 characters." }
    }
}

data class RegistryNumber(
    private val value: String,
) {
    private val formattedValue: String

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
