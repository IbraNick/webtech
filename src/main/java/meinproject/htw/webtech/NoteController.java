package meinproject.htw.webtech;

import java.time.Instant;
import java.util.List;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class NoteController {

	@Autowired
	NoteService noteSer;

	@PostMapping("/api/notes")
	public Note createNote(@RequestBody Note note) {
		return noteSer.save(note);
	}

	@GetMapping("/api/notes/{id}")
	public Note getNote(@PathVariable String id){
		Long noteId = Long.parseLong(id);
		return noteSer.get(noteId);
	}

	@GetMapping("/api/notes")
	public List<Note> getAllNotes(){
		return noteSer.getAll();
	}

}