package org.example.compare.controller;

import org.example.compare.service.ComparisonGroupService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ComparisonGroupController.class)
class ComparisonGroupControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ComparisonGroupService groupService;

    @Test
    void shouldRejectCreateGroupWithoutProductIds() throws Exception {
        mockMvc.perform(post("/api/comparison-groups")
                        .contentType("application/json")
                        .content("{\"name\":\"QA missing products\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message", containsString("At least one product id")));
    }
}
