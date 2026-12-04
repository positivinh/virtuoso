package io.positivinh.virtuoso.web.security.dummy

import jakarta.servlet.DispatcherType
import jakarta.servlet.RequestDispatcher
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultMatchers

/**
 * The container forwards an error (e.g. a `400` for an unreadable body) to `/error` as an ERROR dispatch.
 * MockMvc does not perform that forward, so the ERROR dispatch is built by hand.
 */
@SpringBootTest
@AutoConfigureMockMvc
class ErrorDispatchTest {

    @Autowired
    lateinit var mvc: MockMvc

    @Test
    fun errorDispatch_unauthenticated_keepsOriginalStatus() {

        mvc.perform(MockMvcRequestBuilders.get("/error")
            .with {
                it.dispatcherType = DispatcherType.ERROR
                it.setAttribute(RequestDispatcher.ERROR_STATUS_CODE, 400)
                it.setAttribute(RequestDispatcher.ERROR_REQUEST_URI, "/api/dummy")
                it
            })
            .andExpect(MockMvcResultMatchers.status().isBadRequest)
    }

    @Test
    fun directRequestToError_unauthenticated_reject() {

        mvc.perform(MockMvcRequestBuilders.get("/error"))
            .andExpect(MockMvcResultMatchers.status().isUnauthorized)
    }
}
