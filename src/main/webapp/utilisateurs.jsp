<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Utilisateurs</title>
    <style>
        table { border-collapse: collapse; width: 80%; margin: auto; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: center; }
        th { background: #f0f0f0; }
        a { margin: 0 5px; text-decoration: none; }
        .add { display: block; width: 150px; margin: 20px auto; text-align: center;
               padding: 10px; background: #28a745; color: white; }
    </style>
</head>
<body>

<h2 align="center">Liste des utilisateurs</h2>

<a class="add" href="ajouter">+ Ajouter</a>

<table>
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Prénom</th>
        <th>Login</th>
        <th>Actions</th>
    </tr>

    <c:forEach items="${liste}" var="u">
        <tr>
            <td>${u.id}</td>
            <td>${u.nom}</td>
            <td>${u.prenom}</td>
            <td>${u.login}</td>
            <td>
                <a href="modifier?id=${u.id}">✏️</a>
                <a href="supprimer?id=${u.id}"
                   onclick="return confirm('Supprimer cet utilisateur ?')">🗑️</a>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
