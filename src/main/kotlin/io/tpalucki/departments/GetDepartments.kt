package io.tpalucki.departments

import io.tpalucki.landregistry.model.DepartmentCode

interface GetDepartments {
    fun getDepartments(): List<DepartmentCode>
}
