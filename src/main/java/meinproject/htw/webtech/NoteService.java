package meinproject.htw.webtech;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NoteService {
    @Autowired
    NoteRepository noteRepo;

    public Note save(Note note) {
        return noteRepo.save(note);
    }

    public Note get(Long id) {
        return noteRepo.findById(id).orElseThrow(RuntimeException::new);
    }

    public List<Note> getAll() {
        List<Note> noteList =  new ArrayList<>();
        noteRepo.findAll().forEach(noteList::add);
        return noteList;
    }
    public void delete(Long id) {
        noteRepo.deleteById(id);
    }
}
