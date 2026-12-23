//package io.github.suruchi8.jobtrackr.application;
//
//import org.springframework.http.MediaType;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
//import org.springframework.context.annotation.Import;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.transaction.annotation.Transactional;
//import io.github.suruchi8.jobtrackr.TestcontainersConfiguration;
//
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//@Import(TestcontainersConfiguration.class)
//@Transactional
//public class ApplicationApiTest {
//    @Autowired
//    private MockMvc mockMvc;
//
//    private String tokenFor(String email) throws Exception {
//        String credientials = """
//                {"email":"%s","password":"password123","fullName":"Test User"}
//                """.formatted(email);
//        mockMvc.perform(post("/api/auth/register")
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(credientials))
//                .andExpect(status().isOk());
//
//    }
//}
