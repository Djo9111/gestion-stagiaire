package com.ex.suiviactivitesservice.service;

import com.ex.suiviactivitesservice.entite.Document;
import com.ex.suiviactivitesservice.repository.DocumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DocumentService {

    @Autowired
    private DocumentRepository documentRepository;

    public Document save(Document document) {
        return documentRepository.save(document);
    }

    public List<Document> findAll() {
        return documentRepository.findAll();
    }

    public Optional<Document> findById(Integer id) {
        return documentRepository.findById(id);
    }

    public void deleteById(Integer id) {
        documentRepository.deleteById(id);
    }

    public List<Document> findByIdStagiaire(Integer idStagiaire) {
        return documentRepository.findByIdstagiaire(idStagiaire);
    }

    public List<Document> findByIdTache(Integer idTache) {
        return documentRepository.findByIdtache(idTache);
    }

    public Document updateDocument(Integer id, Document documentDetails) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document introuvable avec l'id: " + id));

        document.setType(documentDetails.getType());
        document.setDate(documentDetails.getDate());
        document.setIdstagiaire(documentDetails.getIdstagiaire());
        document.setIdtache(documentDetails.getIdtache());

        return documentRepository.save(document);
    }
}
