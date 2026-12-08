package meinproject.htw.webtech;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.Instant;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class NoteDeletionTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private NoteRepository noteRepository;

    @Test
    void deletesOnlyTheRequestedNote() throws Exception {
        Instant createdAt = Instant.parse("2026-10-10T14:30:00Z");
        Note first = noteRepository.save(new Note(null, "Erste Notiz", "Text 1", createdAt));
        Note second = noteRepository.save(new Note(null, "Zweite Notiz", "Text 2", createdAt));

        mockMvc.perform(delete("/api/notes/{id}", first.getId()))
                .andExpect(status().isNoContent());

        assertThat(noteRepository.findById(first.getId())).isEmpty();
        assertThat(noteRepository.findById(second.getId())).isPresent();
    }
}