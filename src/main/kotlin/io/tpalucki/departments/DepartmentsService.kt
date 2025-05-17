package io.tpalucki.departments

import io.tpalucki.landregistry.model.Department
import jakarta.inject.Singleton

const val DEPARTMENTS_FILE = "departments.txt"

@Singleton
class DepartmentsService : GetDepartments {
    private val departmentsList: List<Department> = loadDepartments()

    override fun getDepartments(): List<Department> = departmentsList

    private fun loadDepartments(): List<Department> =
        javaClass.classLoader.getResourceAsStream(DEPARTMENTS_FILE)?.bufferedReader()?.useLines { lines ->
            lines
                .map { it.trim() }
                .filter { it.isNotEmpty() && !it.startsWith("#") }
                .map { line ->
                    Department(
                        code = line.substringBefore("–").trim(),
                        name = line.substringAfter("–").trim(),
                    )
                }.toList()
                .sortedBy { it.code }
        } ?: emptyList()
}
