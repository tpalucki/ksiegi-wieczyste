package io.tpalucki.departments

import io.tpalucki.landregistry.model.DepartmentCode
import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.MediaType

/**
 * Department codes available at https://isap.sejm.gov.pl/isap.nsf/download.xsp/WDU20200002249/O/D20202249.pdf
 */
@Path("/departments")
class DepartmentsResource(
    private val getDepartments: GetDepartments,
) {
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    fun getDepartments(): List<DepartmentCode> = getDepartments.getDepartments()
}
