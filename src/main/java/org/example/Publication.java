package org.example;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Publication {
    private String identifiant;
    private Utilisateur createur;
    private List<Message> messages = new ArrayList<>();

    public Publication(String identifiant, Utilisateur createur) {
        this.identifiant = identifiant;
        this.createur = createur;
    }

    public void ajouterMessage(Message m) {
        messages.add(m);
    }

    public void afficherAuteursMessages() {
        Set<String> Vu = new HashSet<>();
        for (Message m : messages) {
            String id = m.getAuteur().getIdentifiant();
            if (!Vu.contains(id)) {
                m.getAuteur().afficherInfos();
                Vu.add(id);

            }
        }
    }
}
