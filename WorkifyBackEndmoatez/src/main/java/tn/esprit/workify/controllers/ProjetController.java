package tn.esprit.workify.controllers;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.workify.entities.Projet;
import tn.esprit.workify.services.IProjetService;

import java.util.List;

@RestController
@RequestMapping("/api/projets")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ProjetController {

    private final IProjetService projetService;


    @PostMapping
    public ResponseEntity<Projet> createProjet(@RequestBody Projet projet) {
        Projet created = projetService.createProjet(projet);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<List<Projet>> getAllProjets() {
        List<Projet> projets = projetService.getAllProjets();
        return ResponseEntity.ok(projets);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Projet> getProjetById(@PathVariable Integer id) {
        Projet projet = projetService.getProjetById(id);
        return ResponseEntity.ok(projet);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Projet> updateProjet(
            @PathVariable Integer id,
            @RequestBody Projet projet) {
        Projet updated = projetService.updateProjet(id, projet);
        return ResponseEntity.ok(updated);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProjet(@PathVariable Integer id) {
        projetService.deleteProjet(id);
        return ResponseEntity.noContent().build();
    }
}
