package org.example;

interface Utilisateur {
    String getIdentifiant();
    void afficherInfos();
}

public class NGL_test {
    public static void main(String[] args) {
        UtilisateurInscrit u1 = new UtilisateurInscrit("u174", "Loic", "NAIVOMAHEFA", "antenaina.2@mail.hei.school");
        UtilisateurAnonyme Ua1 = new UtilisateurAnonyme("anonymous42");
        UtilisateurAnonyme Ua2 = new UtilisateurAnonyme("anonymous99");


        Publication pub = new Publication("pulication n°1", u1);


        pub.ajouterMessage(new Message("Coucou!", false, u1));
        pub.ajouterMessage(new Message("Ahoana ihany le zavatra e! XD ", true, Ua1));
        pub.ajouterMessage(new Message("Encore moi, l'anonyme :3.", false, Ua1));
        pub.ajouterMessage(new Message("ça va ve enao e? :).", false, Ua2));


        System.out.println("Auteur(s) qui ont envoyé(s) des messages sur la publication :");
        pub.afficherAuteursMessages();
    }
}