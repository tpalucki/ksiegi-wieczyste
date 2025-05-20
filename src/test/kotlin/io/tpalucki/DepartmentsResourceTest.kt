package io.tpalucki

import io.quarkus.test.junit.QuarkusTest
import io.restassured.RestAssured.given
import org.junit.jupiter.api.Test

@QuarkusTest
class DepartmentsResourceTest {
    @Test
    fun testDepartmentsEndpoint() {
        given()
            .`when`()
            .get("/departments")
            .then()
            .statusCode(200)
    }
}
