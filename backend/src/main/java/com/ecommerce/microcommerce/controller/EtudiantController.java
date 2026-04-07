package com.ecommerce.microcommerce.controller;

import com.ecommerce.microcommerce.model.Etudiant;
import com.ecommerce.microcommerce.service.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
@CrossOrigin(origins = "*")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    // GET - Récupérer tous les étudiants
    @GetMapping
    public List<Etudiant> getAllEtudiants() {
        return etudiantService.getAllEtudiants();  // ← utilise cette méthode
    }

    // GET - Récupérer un étudiant par ID
    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> getEtudiantById(@PathVariable Long id) {
        Etudiant etudiant = etudiantService.getEtudiantById(id);  // ← utilise cette méthode
        if (etudiant != null) {
            return ResponseEntity.ok(etudiant);
        }
        return ResponseEntity.notFound().build();
    }

    // GET - Récupérer un étudiant par CIN
    @GetMapping("/cin/{cin}")
    public ResponseEntity<Etudiant> getEtudiantByCin(@PathVariable String cin) {
        Etudiant etudiant = etudiantService.getEtudiantByCin(cin);  // ← utilise cette méthode
        if (etudiant != null) {
            return ResponseEntity.ok(etudiant);
        }
        return ResponseEntity.notFound().build();
    }

    // POST - Créer un nouvel étudiant
    @PostMapping
    public ResponseEntity<Etudiant> createEtudiant(@RequestBody Etudiant etudiant) {
        try {
            Etudiant created = etudiantService.createEtudiant(etudiant);  // ← utilise cette méthode
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // PUT - Mettre à jour un étudiant
    @PutMapping("/{id}")
    public ResponseEntity<Etudiant> updateEtudiant(@PathVariable Long id, @RequestBody Etudiant etudiant) {
        Etudiant updated = etudiantService.updateEtudiant(id, etudiant);  // ← utilise cette méthode
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE - Supprimer un étudiant
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEtudiant(@PathVariable Long id) {
        if (etudiantService.deleteEtudiant(id)) {  // ← utilise cette méthode
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

