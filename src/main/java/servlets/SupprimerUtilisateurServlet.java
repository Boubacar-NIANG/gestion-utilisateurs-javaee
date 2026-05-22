package servlets;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

import dao.*;
import beans.Utilisateur;

@WebServlet("/supprimer")
public class SupprimerUtilisateurServlet extends HttpServlet {

    private UtilisateurDAO dao = new UtilisateurDAOImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        dao.delete(id);
        response.sendRedirect("utilisateurs");
    }
}
