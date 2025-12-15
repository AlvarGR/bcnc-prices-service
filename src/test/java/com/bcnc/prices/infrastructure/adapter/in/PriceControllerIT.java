package com.bcnc.prices.infrastructure.adapter.in;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class PriceControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void test1_price_at_10_on_day_14() throws Exception {
        mockMvc.perform(get("/api/prices")
                .param("date", "2020-06-14T10:00:00")
                .param("productId", "35455")
                .param("brandId", "1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.price").value(35.50))
            .andExpect(jsonPath("$.priceList").value(1));
    }

    @Test
    void test2_price_at_16_on_day_14() throws Exception {
        mockMvc.perform(get("/api/prices")
                .param("date", "2020-06-14T16:00:00")
                .param("productId", "35455")
                .param("brandId", "1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.price").value(25.45))
            .andExpect(jsonPath("$.priceList").value(2));
    }

    @Test
    void test3_price_at_21_on_day_14() throws Exception {
        mockMvc.perform(get("/api/prices")
                .param("date", "2020-06-14T21:00:00")
                .param("productId", "35455")
                .param("brandId", "1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.price").value(35.50))
            .andExpect(jsonPath("$.priceList").value(1));
    }

    @Test
    void test4_price_at_10_on_day_15() throws Exception {
        mockMvc.perform(get("/api/prices")
                .param("date", "2020-06-15T10:00:00")
                .param("productId", "35455")
                .param("brandId", "1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.price").value(30.50))
            .andExpect(jsonPath("$.priceList").value(3));
    }

    @Test
    void test5_price_at_21_on_day_16() throws Exception {
        mockMvc.perform(get("/api/prices")
                .param("date", "2020-06-16T21:00:00")
                .param("productId", "35455")
                .param("brandId", "1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.price").value(38.95))
            .andExpect(jsonPath("$.priceList").value(4));
    }
}
