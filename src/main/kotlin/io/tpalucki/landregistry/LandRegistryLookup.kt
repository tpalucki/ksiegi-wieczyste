package io.tpalucki.landregistry

typealias RegistryType = String
typealias Location = String
typealias Owner = String
typealias RegistryNumberString = String

data class LandRegistryLookup(
    private val identifier: LandRegisterId,
    private val registryNumber: RegistryNumberString,
    private val registryType: RegistryType,
    private val registryWriteTimestamp: String,
    private val registryCloseTimestamp: String,
    private val locations: List<Location>,
    private val owners: List<Owner>,
)
