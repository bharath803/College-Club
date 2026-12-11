package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Modal.Club;
import com.example.demo.Services.ClubService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
public class ClubController {

    private final ClubService clubservice;

    public ClubController(ClubService clubservice) {
        this.clubservice = clubservice;
    }

    @GetMapping("/clubs")
    public ResponseEntity<List<Club>> getAllClubs() {
        return ResponseEntity.ok(clubservice.getAllClubs());
    }

    @GetMapping("/clubs/{id}")
    public ResponseEntity<Club> getClubById(@PathVariable Long id) {
        return clubservice.getClubById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/clubs")
    public ResponseEntity<Club> addClub(@RequestBody Club club) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clubservice.addClub(club));
    }

    @PutMapping("/clubs/{id}")
    public ResponseEntity<Club> updateClub(@PathVariable Long id, @RequestBody Club club) {
        return clubservice.updateClub(id, club)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/clubs/{id}")
    public ResponseEntity<String> deleteClub(@PathVariable Long id) {
        if (clubservice.deleteClub(id)) {
            return ResponseEntity.ok("club id deleted");
        }
        return ResponseEntity.notFound().build();
    } 
}