package servlets;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

import dao.*;
import beans.Utilisateur;

@WebServlet("/modifier")
public class ModifierUtilisateurServlet extends HttpServlet {

    private UtilisateurDAO dao = new UtilisateurDAOImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Utilisateur u = dao.findAll().stream()
                .filter(x -> x.getId() == id)
                .findFirst().orElse(null);

        request.setAttribute("u", u);
        request.getRequestDispatcher("/modifier.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Utilisateur u = new Utilisateur(
            Integer.parseInt(request.getParameter("id")),
            request.getParameter("nom"),
            request.getParameter("prenom"),
            request.getParameter("login"),
            request.getParameter("password")
        );

        dao.update(u);
        response.sendRedirect("utilisateurs");
    }
}
