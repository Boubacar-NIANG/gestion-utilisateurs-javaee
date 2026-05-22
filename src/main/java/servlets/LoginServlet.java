package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

import dao.*;
import beans.Utilisateur;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UtilisateurDAO dao = new UtilisateurDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String login = request.getParameter("login");
        String password = request.getParameter("password");

        Utilisateur u = dao.findByLogin(login);

        if (u != null && u.getPassword().equals(password)) {
            HttpSession session = request.getSession();
            session.setAttribute("user", u);

            response.sendRedirect("utilisateurs");
        } else {
            request.setAttribute("error", "Login ou mot de passe incorrect");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
