package org.example;

public  class UtilisateurAnonyme implements Utilisateur {

    private String identifiant;

    public UtilisateurAnonyme(String identifiant) {

        this.identifiant = identifiant;
    }

    @Override
    public String getIdentifiant() {
        return identifiant;
    }

    @Override
    public void afficherInfos() {
        System.out.println("Anonyme: " + identifiant);
    }
}