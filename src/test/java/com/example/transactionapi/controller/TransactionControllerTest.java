package com.example.transactionapi.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void searchReturnsOnlyPendingTransactionsThatStartWithS() throws Exception {
        mockMvc.perform(get("/api/transactions/search")
                        .param("status", "PENDING")
                        .param("idPrefix", "S"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(4)))
                .andExpect(jsonPath("$[*].transactionId", everyItem(startsWith("S"))))
                .andExpect(jsonPath("$[*].status", everyItem(is("PENDING"))))
                .andExpect(jsonPath("$[*].transactionId", containsInAnyOrder("S1001", "S1002", "S1005", "S1006")));
    }

    @Test
    void searchReturnsBadRequestWhenRequiredParameterIsMissing() throws Exception {
        mockMvc.perform(get("/api/transactions/search")
                        .param("status", "PENDING"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message", is("idPrefix is required")));
    }

    @Test
    void searchReturnsBadRequestWhenStatusIsInvalid() throws Exception {
        mockMvc.perform(get("/api/transactions/search")
                        .param("status", "WAITING")
                        .param("idPrefix", "S"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message", is("status has an invalid value: WAITING")));
    }

    @Test
    void getByIdReturnsTransactionWhenFound() throws Exception {
        mockMvc.perform(get("/api/transactions/S1001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.transactionId", is("S1001")))
                .andExpect(jsonPath("$.referenceId", is("REF-2026-001")));
    }

    @Test
    void getByIdReturnsNotFoundWhenMissing() throws Exception {
        mockMvc.perform(get("/api/transactions/UNKNOWN"))
                .andExpect(status().isNotFound());
    }

    @Test
    void searchReturnsEmptyArrayWhenNoTransactionsMatch() throws Exception {
        mockMvc.perform(get("/api/transactions/search")
                        .param("status", "PENDING")
                        .param("idPrefix", "Z"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }
}
