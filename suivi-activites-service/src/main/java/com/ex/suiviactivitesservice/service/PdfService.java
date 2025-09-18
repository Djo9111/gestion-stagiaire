package com.ex.suiviactivitesservice.service;

import com.ex.suiviactivitesservice.objet.Personne;
import com.ex.suiviactivitesservice.objet.Stagiaire;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.time.LocalDate;

@Service
public class PdfService {

    public void generateAttestationPdf(Personne stagiaire, String cheminFichier) throws Exception {
        Document doc = new Document();
        PdfWriter.getInstance(doc, new FileOutputStream(cheminFichier));
        doc.open();

        Font titreFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
        Font contenuFont = FontFactory.getFont(FontFactory.HELVETICA, 12);

        doc.add(new Paragraph("ATTESTATION DE STAGE", titreFont));
        doc.add(new Paragraph("\n"));
        doc.add(new Paragraph("Nous certifions que M./Mme " + stagiaire.getPrenom() + " " + stagiaire.getNom() +
                " a effectué un stage au sein de notre organisation.", contenuFont));
        doc.add(new Paragraph("Durée du stage : ... à ...", contenuFont));
        doc.add(new Paragraph("Date de délivrance : " + LocalDate.now(), contenuFont));
        doc.close();
    }
}
