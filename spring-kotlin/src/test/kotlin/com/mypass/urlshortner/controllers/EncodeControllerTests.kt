package com.mypass.urlshortner.controllers

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.post

@SpringBootTest
@AutoConfigureMockMvc
class EncodeControllerTests {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Test
    fun shouldEncodeUrl() {
        mockMvc.post("/encode") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"url": "https://example.com"}"""
        }.andExpect {
            status { isOk() }
        }
    }
}
