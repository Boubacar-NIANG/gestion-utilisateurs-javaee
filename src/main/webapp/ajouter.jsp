<!DOCTYPE html>
<html>
<head>
    <title>Ajouter utilisateur</title>
    <link rel="stylesheet" href="css/form.css">
</head>
<body>

<div class="container">
    <h2>Ajouter un utilisateur</h2>

    <form method="post">
        <div class="form-group">
            <label>Nom</label>
            <input name="nom" required>
        </div>

        <div class="form-group">
            <label>Prenom</label>
            <input name="prenom" required>
        </div>

        <div class="form-group">
            <label>Login</label>
            <input name="login" required>
        </div>

        <div class="form-group">
            <label>Mot de passe</label>
            <input type="password" name="password" required>
        </div>

        <button type="submit">Ajouter</button>
    </form>

    <div class="actions">
        <a href="utilisateurs">Retour a la liste</a>
    </div>
</div>

</body>
</html>
