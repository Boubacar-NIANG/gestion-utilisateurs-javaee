package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

import dao.*;
import beans.Utilisateur;

@WebServlet("/utilisateurs")
public class UtilisateurServlet extends HttpServlet {

    private UtilisateurDAO dao = new UtilisateurDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        List<Utilisateur> liste = dao.findAll();
        request.setAttribute("liste", liste);

        request.getRequestDispatcher("/utilisateurs.jsp").forward(request, response);
    }
}
