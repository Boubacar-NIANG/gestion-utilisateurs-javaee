<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Modifier utilisateur</title>
    <link rel="stylesheet" href="css/form.css">
</head>
<body>

<div class="container">
    <h2>Modifier utilisateur</h2>

    <form method="post">
        <input type="hidden" name="id" value="${u.id}">

        <div class="form-group">
            <label>Nom</label>
            <input name="nom" value="${u.nom}" required>
        </div>

        <div class="form-group">
            <label>Prenom</label>
            <input name="prenom" value="${u.prenom}" required>
        </div>

        <div class="form-group">
            <label>Login</label>
            <input name="login" value="${u.login}" required>
        </div>

        <div class="form-group">
            <label>Mot de passe</label>
            <input type="password" name="password" value="${u.password}" required>
        </div>

        <button type="submit">Modifier</button>
    </form>

    <div class="actions">
        <a href="utilisateurs">Retour a la liste</a>
    </div>
</div>

</body>
</html>
