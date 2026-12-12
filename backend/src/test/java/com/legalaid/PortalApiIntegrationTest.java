package com.legalaid;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Integration tests verifying all REST APIs, database queries, error handling,
 * and chatbot rules against an in-memory database seeded with data.sql.
 */
@SpringBootTest
@AutoConfigureMockMvc
class PortalApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnAllLegalRights() throws Exception {
        mockMvc.perform(get("/api/rights"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(7))))
                .andExpect(jsonPath("$[0].title", notNullValue()));
    }

    @Test
    void shouldReturnLegalRightByIdAndHandleMissingId() throws Exception {
        mockMvc.perform(get("/api/rights/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.category", is("Fundamental Rights")));

        mockMvc.perform(get("/api/rights/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(404)))
                .andExpect(jsonPath("$.message", notNullValue()));
    }

    @Test
    void shouldFilterRightsByCategoryAndSearchByKeyword() throws Exception {
        mockMvc.perform(get("/api/rights/category/Consumer Rights"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))))
                .andExpect(jsonPath("$[0].category", is("Consumer Rights")));

        mockMvc.perform(get("/api/rights/search").param("keyword", "Article 22"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));

        mockMvc.perform(get("/api/rights/search").param("keyword", "   "))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(400)));
    }

    @Test
    void shouldReturnFreeLegalAidServices() throws Exception {
        mockMvc.perform(get("/api/legal-aid"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))))
                .andExpect(jsonPath("$[0].officialSourceUrl", is("https://nalsa.gov.in")));

        mockMvc.perform(get("/api/legal-aid/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)));

        mockMvc.perform(get("/api/legal-aid/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturnAndSearchOfficialResources() throws Exception {
        mockMvc.perform(get("/api/resources"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(5))));

        mockMvc.perform(get("/api/resources/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.organisationName", is("Karnataka State Legal Services Authority (KSLSA)")));

        mockMvc.perform(get("/api/resources/search").param("keyword", "NALSA"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));
    }

    @Test
    void shouldReturnAndSearchFaqs() throws Exception {
        mockMvc.perform(get("/api/faqs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(5))));

        mockMvc.perform(get("/api/faqs/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)));

        mockMvc.perform(get("/api/faqs/search").param("keyword", "Lok Adalat"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));
    }

    @Test
    void shouldPerformGlobalSearchAcrossModules() throws Exception {
        mockMvc.perform(get("/api/search").param("q", "consumer rights"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.query", is("consumer rights")))
                .andExpect(jsonPath("$.totalResults", greaterThanOrEqualTo(1)))
                .andExpect(jsonPath("$.results[0].title", notNullValue()))
                .andExpect(jsonPath("$.results[0].contentType", notNullValue()))
                .andExpect(jsonPath("$.results[0].pageIdentifier", notNullValue()));

        mockMvc.perform(get("/api/search").param("q", ""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(400)));
    }

    @Test
    void shouldRespondToChatbotMessagesAndRejectBlankInput() throws Exception {
        mockMvc.perform(post("/api/chatbot/message")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"message\":\"What is free legal aid?\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.topic", is("Free Legal Aid")))
                .andExpect(jsonPath("$.reply", notNullValue()))
                .andExpect(jsonPath("$.disclaimer", notNullValue()))
                .andExpect(jsonPath("$.suggestedQuestions", hasSize(greaterThanOrEqualTo(1))));

        mockMvc.perform(post("/api/chatbot/message")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"message\":\"Something completely unrelated xyz123\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.topic", is("General Information")))
                .andExpect(jsonPath("$.suggestedQuestions", hasSize(greaterThanOrEqualTo(1))));

        mockMvc.perform(post("/api/chatbot/message")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"message\":\"   \"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(400)));
    }

    @Test
    void shouldEnforceAwarenessBoundariesCorsAndReadOnlySafety() throws Exception {
        mockMvc.perform(post("/api/chatbot/message")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"message\":\"Can you advise me and connect me with a lawyer for my case?\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.topic", is("Boundaries & Awareness Scope")))
                .andExpect(jsonPath("$.officialSourceUrl", is("https://nalsa.gov.in")));

        mockMvc.perform(get("/api/rights/not-a-number"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(400)));

        mockMvc.perform(post("/api/rights")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Fake Right\"}"))
                .andExpect(status().isMethodNotAllowed())
                .andExpect(jsonPath("$.status", is(405)));

        mockMvc.perform(get("/api/rights")
                        .header("Origin", "http://localhost:5500"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:5500"));
    }

    @Test
    void shouldReturnHealthAndCategories() throws Exception {
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is("UP")))
                .andExpect(jsonPath("$.database", is("UP")));

        mockMvc.perform(get("/api/rights/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(7)));
    }

    @Test
    void shouldHandlePunctuationInSearchAndTargetedChatbotTopics() throws Exception {
        mockMvc.perform(get("/api/search").param("q", "consumer, rights!"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalResults", greaterThanOrEqualTo(1)));

        mockMvc.perform(post("/api/chatbot/message")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"message\":\"How do I apply for a consumer refund?\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.topic", is("Consumer Rights")));

        mockMvc.perform(post("/api/chatbot/message")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"message\":\"Who is eligible for help?\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.topic", is("Free Legal Aid")));

        mockMvc.perform(post("/api/chatbot/message")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"message\":\"Can I sue someone?\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.topic", is("Boundaries & Awareness Scope")));

        mockMvc.perform(post("/api/chatbot/message")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"message\":\"What is a Zero FIR?\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.topic", is("Filing an FIR & Zero FIR")));
    }

    @Test
    void shouldSupportCorsPreflightAndRejectMalformedJson() throws Exception {
        mockMvc.perform(options("/api/chatbot/message")
                        .header("Origin", "http://localhost:5500")
                        .header("Access-Control-Request-Method", "POST")
                        .header("Access-Control-Request-Headers", "Content-Type"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:5500"))
                .andExpect(header().string("Access-Control-Allow-Methods", containsString("POST")));

        mockMvc.perform(get("/api/rights")
                        .header("Origin", "null"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", "null"));

        mockMvc.perform(post("/api/chatbot/message")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"message\": broken json"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(400)))
                .andExpect(jsonPath("$.message", notNullValue()));
    }
}
