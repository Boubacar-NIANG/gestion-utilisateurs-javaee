package gestion;

import dao.*;
import beans.Utilisateur;

public class TestDAO {
    public static void main(String[] args) {
        UtilisateurDAO dao = new UtilisateurDAOImpl();

        for (Utilisateur u : dao.findAll()) {
            System.out.println(u.getNom() + " " + u.getPrenom());
        }
    }
}
