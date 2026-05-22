package dao;

import java.util.List;
import beans.Utilisateur;

public interface UtilisateurDAO {

    List<Utilisateur> findAll();

    Utilisateur findByLogin(String login);

    void add(Utilisateur u);

    void update(Utilisateur u);

    void delete(int id);
}
