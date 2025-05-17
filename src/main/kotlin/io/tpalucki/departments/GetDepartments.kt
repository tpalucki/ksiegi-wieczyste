package io.tpalucki.departments

import io.tpalucki.landregistry.model.Department

interface GetDepartments {
    fun getDepartments(): List<Department>
}
