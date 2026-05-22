<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="beans.Utilisateur" %>
<!DOCTYPE html>
<html>
<head>
    <title>Test Bean</title>
</head>
<body>

<%
    Utilisateur u = new Utilisateur("Fall", "Assane", "azoufal", "passer");
%>

<h2>Test JavaBean Utilisateur</h2>
<p>Nom : <%= u.getNom() %></p>
<p>Prénom : <%= u.getPrenom() %></p>
<p>Login : <%= u.getLogin() %></p>

</body>
</html>
