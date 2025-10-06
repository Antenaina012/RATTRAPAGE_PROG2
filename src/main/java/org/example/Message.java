package org.example;

import java.time.LocalDateTime;

public class Message {
        private String texte;
        private LocalDateTime dateHeure;
        private boolean confidentiel;
        private Utilisateur auteur;

    public Message(String texte, boolean confidentiel, Utilisateur auteur) {
        this.texte = texte;
        this.confidentiel = confidentiel;
        this.auteur = auteur;
        this.dateHeure = LocalDateTime.now();
    }

    public Utilisateur getAuteur() {

        return auteur;


    }
}