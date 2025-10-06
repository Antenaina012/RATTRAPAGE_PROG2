package org.example;

public class UtilisateurInscrit implements Utilisateur {
    private String identifiant;
    private String prenom;
    private String nom;
    private String email;

    public UtilisateurInscrit(String identifiant, String prenom, String nom, String email) {
        this.identifiant = identifiant;
        this.prenom = prenom;
        this.nom = nom;
        this.email = email;
    }

    @Override
    public String getIdentifiant() {
        return identifiant;
    }

    @Override
    public void afficherInfos() {
        System.out.println("Inscrit: " + identifiant + ", " + nom + ", " + prenom + ", " + email);
    }
}