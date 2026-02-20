<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Bienvenue</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .menu { margin: 20px 0; }
        .menu a { display: inline-block; margin: 10px; padding: 10px 20px; 
                  background-color: #4CAF50; color: white; text-decoration: none; 
                  border-radius: 5px; }
        .menu a:hover { background-color: #45a049; }
        .logout { float: right; }
    </style>
</head>
<body>
    <h2>Bienvenue ${sessionScope.user}</h2>
    <a href="logout" class="logout">Déconnexion</a>
    <div class="menu">
        <a href="products">Gérer les Produits</a>
        <a href="purchases">Gérer les Achats</a>
        <a href="sales">Gérer les Ventes</a>
    </div>
</body>
</html>
