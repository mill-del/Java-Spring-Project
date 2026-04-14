package com.example.javaspringproject.controller;
import com.example.javaspringproject.dto.JournalistDto;
import com.example.javaspringproject.service.JournalistService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/journalists")
@RequiredArgsConstructor
public class JournalistController {

    private final JournalistService journalistService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(journalistService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable(name = "id") Long id) {
        return new ResponseEntity<>(journalistService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> addJournalist(@RequestBody JournalistDto journalistDto) {
        journalistService.addJournalist(journalistDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateJournalist(
            @PathVariable(name = "id") Long id,
            @RequestBody JournalistDto journalistDto
    ) {
        journalistService.updateJournalist(id, journalistDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteJournalist(@PathVariable(name = "id") Long id) {
        journalistService.deleteJournalist(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}

