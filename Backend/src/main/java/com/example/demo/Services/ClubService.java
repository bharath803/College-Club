package com.example.demo.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.Modal.Club;
import com.example.demo.Repository.ClubRepository;

@Service
public class ClubService {

    private final ClubRepository clubRepo;

    public ClubService(ClubRepository clubRepo) {
        this.clubRepo = clubRepo;
    }

    public List<Club> getAllClubs() {
        return clubRepo.findAll();
    }

    public Optional<Club> getClubById(Long id) {
        return clubRepo.findById(id);
    }

    public Club addClub(Club club) {
        return clubRepo.save(club); 
    }

    public Optional<Club> updateClub(Long id, Club newData) {
        return clubRepo.findById(id).map(existing -> {
            existing.setCoordinator(newData.getCoordinator());
            existing.setContact(newData.getContact());
            existing.setEmail(newData.getEmail());
            existing.setCategory(newData.getCategory());
            return clubRepo.save(existing);
        });
    }

    public boolean deleteClub(Long id) {
        if (!clubRepo.existsById(id)) {
            return false;
        }
        clubRepo.deleteById(id);
        return true;
    }
}