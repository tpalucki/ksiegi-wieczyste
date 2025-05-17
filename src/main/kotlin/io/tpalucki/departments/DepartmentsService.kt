package io.tpalucki.departments

import io.tpalucki.landregistry.model.DepartmentCode
import jakarta.inject.Singleton

@Singleton
class DepartmentsService : GetDepartments {
    override fun getDepartments(): List<DepartmentCode> = listOf()
}
