package meinproject.htw.webtech;

import com.google.errorprone.annotations.InlineMeValidationDisabled;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.Instant;

@Entity
public class Note {

	@Id
	@GeneratedValue
	private Long id;
	private String title;
	private String transcript;
	private Instant createdAt;

	public Note() {}

	public Note(Long id, String title, String transcript, Instant createdAt) {
		this.id = id;
		this.title = title;
		this.transcript = transcript;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public String getTranscript() {
		return transcript;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}
}