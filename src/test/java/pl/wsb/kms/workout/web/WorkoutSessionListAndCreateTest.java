package pl.wsb.kms.workout.web;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// in-memory database filled from data.sql; every test is rolled back
@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureTestDatabase
@Transactional
class WorkoutSessionListAndCreateTest {

    @Autowired
    private MockMvc mvc;

    @Test
    @DisplayName("GET returns all sessions, from the most recent")
    void listsSessions() throws Exception {
        mvc.perform(get("/api/workout-sessions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].id", contains(2, 4, 3, 1)));
    }

    @Test
    @DisplayName("POST saves a session and gives 201 with its address")
    void createsSession() throws Exception {
        mvc.perform(postSession(1, 2, 50))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", startsWith("/api/workout-sessions/")))
                .andExpect(jsonPath("$.traineeName").value("Michal Kowalczyk"))
                .andExpect(jsonPath("$.planTemplateTitle").value("Push Pull Legs Pro"));
    }

    @Test
    @DisplayName("POST with invalid data gives 400")
    void rejectsInvalidData() throws Exception {
        mvc.perform(postSession(1, 2, 0)).andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST for an unknown trainee gives 404 as ProblemDetail")
    void unknownTrainee() throws Exception {
        mvc.perform(postSession(999, 2, 50))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    @DisplayName("POST for an unknown plan template gives 404 as ProblemDetail")
    void unknownPlanTemplate() throws Exception {
        mvc.perform(postSession(1, 999, 50))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    private static MockHttpServletRequestBuilder postSession(long traineeId, long planTemplateId, int durationMinutes) {
        return post("/api/workout-sessions")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "traineeId": %d,
                          "planTemplateId": %d,
                          "performedAt": "2026-12-01T10:00:00",
                          "durationMinutes": %d,
                          "perceivedEffort": 6
                        }
                        """.formatted(traineeId, planTemplateId, durationMinutes));
    }
}
