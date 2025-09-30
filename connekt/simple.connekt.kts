import org.assertj.core.api.Assertions.assertThat

val host = "http://localhost:8088"
val defaultLastName = "Ivanov"


GET("$host/path") {
    header("Accept", "application/json")
    queryParam("param", "value")
}

// name
val csrfToken by GET("http://localhost:8088/login") {
} then {
    val csrfRegex = """<input\s+name="_csrf"\s+type="hidden"\s+value="([^"]+)"\s*/>""".toRegex()

    csrfRegex.find(body!!.string())?.groupValues?.get(1)
}

POST("$host/login") {
    formData {
        field("username", "user")
        field("password", "af7cd4e5-6eb7-494b-aa98-54075a578bc6")
        field("_csrf", csrfToken ?: "")
    }
}

GET("$host/rest/vets/{id}") {
    pathParam("id", "1")
    basicAuth("user", "6e58c715-51b4-4ba0-814c-60a18d2cc601")
}

val createdVetId by POST("$host/rest/vets") {
    header("Content-Type", "application/json")
    header("X-CSRF-TOKEN", csrfToken!!)
    basicAuth("user", "045f758a-63f0-44ac-aa4a-dff27a58ed59")
    body(
        """
        {
            "lastName": "Ivanov"
        }
        """.trimIndent()
    )
} then {
    jsonPath().read<Int>("$.id")
}

GET("http://localhost:8088/rest/vets/{id}") {
    pathParam("id", createdVetId)
    header("X-CSRF-TOKEN", csrfToken!!)
    basicAuth("user", "045f758a-63f0-44ac-aa4a-dff27a58ed59")
} then {
    val lastName = jsonPath().read<String>("$.lastName")
    assertThat("Ivanov").isEqualTo(lastName)
}


GET("http://localhost:8088/rest/vets/{id}") {
    pathParam("id", "")
}

GET("$host/rest/vets/{id}") {
    pathParam("id", "2")
} then {

}



// Get vet by ID
GET("$host/rest/vets/{id}") {
    pathParam("id", "1")
    basicAuth("user", "6e58c715-51b4-4ba0-814c-60a18d2cc601")
} then {
    // Verify response structure
    val vetId = jsonPath().read<Int>("$.id")
    val lastName = jsonPath().read<String>("$.lastName")
    val specialityIds = jsonPath().read<List<Int>>("$.specialityIds")

    assertThat(vetId).isEqualTo(1)
    assertThat(lastName).isNotNull()
    println("Retrieved vet: ID=$vetId, lastName=$lastName, specialities=$specialityIds")
}




POST("http://localhost:8088/rest/vets") {
    header("Content-Type", "application/json")
    body(
        """
        {
            "lastName": "Rodrigez"
        }
        """.trimIndent()
    )

}
