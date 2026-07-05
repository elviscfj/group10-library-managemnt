package com.group10;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private long createBook(String title) throws Exception {
        String body = mockMvc.perform(post("/api/books")
                    .with(httpBasic("admin", "password"))
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("{\"title\":\"" + title + "\",\"author\":\"A\",\"available\":true}"))
               .andExpect(status().isCreated())
               .andReturn().getResponse().getContentAsString();
        Number id = JsonPath.read(body, "$.id");
        return id.longValue();
    }

    // ---- Retrieve (public) ----

    @Test
    void getAllReturnsBooks() throws Exception {
        mockMvc.perform(get("/api/books"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$[0].title").exists());
    }

    @Test
    void getOneUnknownReturns404() throws Exception {
        mockMvc.perform(get("/api/books/99999"))
               .andExpect(status().isNotFound());
    }

    @Test
    void searchByTitleFindsMatch() throws Exception {
        mockMvc.perform(get("/api/books/search").param("q", "clean"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$[0].title").value("Clean Code"));
    }

    @Test
    void searchByAuthorFindsMatch() throws Exception {
        mockMvc.perform(get("/api/books/search").param("q", "hunt"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$[0].author").value("Hunt & Thomas"));
    }

    // ---- Create (auth required) ----

    @Test
    void createReturns201() throws Exception {
        mockMvc.perform(post("/api/books")
                    .with(httpBasic("admin", "password"))
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("{\"title\":\"Refactoring\",\"author\":\"Martin Fowler\",\"available\":true}"))
               .andExpect(status().isCreated())
               .andExpect(jsonPath("$.id").exists())
               .andExpect(jsonPath("$.title").value("Refactoring"));
    }

    @Test
    void createWithBlankTitleReturns400() throws Exception {
        mockMvc.perform(post("/api/books")
                    .with(httpBasic("admin", "password"))
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("{\"title\":\"\",\"author\":\"Nobody\"}"))
               .andExpect(status().isBadRequest());
    }

    @Test
    void createWithoutAuthReturns401() throws Exception {
        mockMvc.perform(post("/api/books")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("{\"title\":\"NoAuth\",\"author\":\"A\",\"available\":true}"))
               .andExpect(status().isUnauthorized());
    }

    // ---- Update (auth required) ----

    @Test
    void updateReturns200() throws Exception {
        long id = createBook("Temp");
        mockMvc.perform(put("/api/books/" + id)
                    .with(httpBasic("admin", "password"))
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("{\"title\":\"Temp Updated\",\"author\":\"A\",\"available\":false}"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.title").value("Temp Updated"));
    }

    @Test
    void updateUnknownReturns404() throws Exception {
        mockMvc.perform(put("/api/books/99999")
                    .with(httpBasic("admin", "password"))
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("{\"title\":\"X\",\"author\":\"Y\",\"available\":true}"))
               .andExpect(status().isNotFound());
    }

    // ---- Delete (auth required) ----

    @Test
    void deleteReturns204() throws Exception {
        long id = createBook("ToDelete");
        mockMvc.perform(delete("/api/books/" + id)
                    .with(httpBasic("admin", "password")))
               .andExpect(status().isNoContent());
    }

    @Test
    void deleteUnknownReturns404() throws Exception {
        mockMvc.perform(delete("/api/books/99999")
                    .with(httpBasic("admin", "password")))
               .andExpect(status().isNotFound());
    }

    @Test
    void deleteWithoutAuthReturns401() throws Exception {
        mockMvc.perform(delete("/api/books/1"))
               .andExpect(status().isUnauthorized());
    }
}
