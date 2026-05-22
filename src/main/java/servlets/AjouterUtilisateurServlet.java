package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

import dao.*;
import beans.Utilisateur;

@WebServlet("/ajouter")
public class AjouterUtilisateurServlet extends HttpServlet {

    private UtilisateurDAO dao = new UtilisateurDAOImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/ajouter.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Utilisateur u = new Utilisateur(
            request.getParameter("nom"),
            request.getParameter("prenom"),
            request.getParameter("login"),
            request.getParameter("password")
        );

        dao.add(u);
        response.sendRedirect("utilisateurs");
    }
}
