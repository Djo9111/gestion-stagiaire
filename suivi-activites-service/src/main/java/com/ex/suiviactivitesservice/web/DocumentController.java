package com.ex.suiviactivitesservice.web;

import com.ex.suiviactivitesservice.entite.Document;
import com.ex.suiviactivitesservice.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    // Créer un document
    @PostMapping
    public Document save(@RequestBody Document document) {
        return documentService.save(document);
    }

    // Lister tous les documents
    @GetMapping
    public List<Document> findAll() {
        return documentService.findAll();
    }

    // Trouver un document par ID
    @GetMapping("/{id}")
    public ResponseEntity<Document> findById(@PathVariable Integer id) {
        Optional<Document> document = documentService.findById(id);
        if (document.isPresent()) {
            return ResponseEntity.ok(document.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Supprimer un document par ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Integer id) {
        documentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Mettre à jour un document
    @PutMapping("/{id}")
    public ResponseEntity<Document> update(@PathVariable Integer id, @RequestBody Document document) {
        try {
            Document updatedDocument = documentService.updateDocument(id, document);
            return ResponseEntity.ok(updatedDocument);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Trouver documents par ID stagiaire
    @GetMapping("/stagiaire/{idstagiaire}")
    public List<Document> findByIdStagiaire(@PathVariable Integer idstagiaire) {
        return documentService.findByIdStagiaire(idstagiaire);
    }

    // Trouver documents par ID tâche
    @GetMapping("/tache/{idtache}")
    public List<Document> findByIdTache(@PathVariable Integer idtache) {
        return documentService.findByIdTache(idtache);
    }
}
