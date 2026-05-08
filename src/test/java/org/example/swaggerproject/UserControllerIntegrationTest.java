package org.example.swaggerproject;


import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class UserControllerIntegrationTest {

    private static final Logger log = LoggerFactory.getLogger(UserControllerIntegrationTest.class);
    @Autowired
    private MockMvc mockMvc;

    @Test
    public void deleteUser() throws Exception {
        mockMvc.perform(delete("/delete").param("id" ,"1")).andExpect(status().isOk());
    }

    @Test
    public void getAllUser() throws Exception {
        mockMvc.perform(get("/allUsers")).andDo(print()).andExpect(status().isOk());
    }


    @Test
    public void CreateUser() throws Exception {
        String json = """
                {
                "name":"Jon",
                "email":"ya.ru",
                "password":"1212"
                }
                """ ;

        mockMvc.perform(MockMvcRequestBuilders.post("/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                ;
        getAllUser();

        }

    @Test
    public void UpdateUser() throws Exception {
        String json = """
                {
                "name":"Jon",
                "email":"ya.ru",
                "password":"1212"
                }
                """ ;
        mockMvc.perform(MockMvcRequestBuilders.put("/update").contentType(MediaType.APPLICATION_JSON).content(json)).andExpect(status().isOk());
    }
}
