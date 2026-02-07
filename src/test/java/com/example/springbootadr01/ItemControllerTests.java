package com.example.springbootadr01;

import com.example.springbootadr01.controller.ItemController;
import com.example.springbootadr01.model.Item;
import com.example.springbootadr01.service.ItemService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ItemController.class)
class ItemControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ItemService itemService;

    @Test
    void getAllItems_ReturnsItemsList() throws Exception {
        when(itemService.getAllItems()).thenReturn(
            Arrays.asList(new Item(1L, "Test", "Description", 9.99))
        );

        mockMvc.perform(get("/api/items"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].name").value("Test"));
    }

    @Test
    void health_ReturnsHealthy() throws Exception {
        mockMvc.perform(get("/api/items/health"))
                .andExpect(status().isOk())
                .andExpect(content().string("healthy"));
    }
}
