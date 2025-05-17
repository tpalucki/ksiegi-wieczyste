package io.tpalucki.landregistry

typealias RegistryType = String
typealias Location = String
typealias Owner = String
typealias RegistryNumberString = String

data class LandRegistryLookup(
    val identifier: LandRegisterId,
    val registryNumber: RegistryNumberString,
    val registryType: RegistryType,
    val registryWriteTimestamp: String,
    val registryCloseTimestamp: String,
    val locations: List<Location>,
    val owners: List<Owner>,
)
