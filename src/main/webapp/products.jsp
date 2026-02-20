<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Gestion des Produits</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        table { width: 100%; border-collapse: collapse; margin: 20px 0; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #4CAF50; color: white; }
        tr:nth-child(even) { background-color: #f2f2f2; }
        form { margin: 20px 0; padding: 20px; border: 1px solid #ddd; border-radius: 5px; }
        input[type="text"], input[type="number"] { width: 200px; padding: 5px; margin: 5px; }
        button { padding: 10px 20px; background-color: #4CAF50; color: white; 
                border: none; border-radius: 5px; cursor: pointer; }
        button:hover { background-color: #45a049; }
        .error { color: red; margin: 10px 0; }
        .back { margin: 10px 0; }
    </style>
</head>
<body>
    <h2>Gestion des Produits</h2>
    <a href="welcome" class="back">← Retour</a>
    
    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>
    
    <h3>Ajouter un produit</h3>
    <form action="products/add" method="post">
        Référence: <input type="text" name="ref" required/><br/>
        Nom: <input type="text" name="name" required/><br/>
        Stock: <input type="number" name="stock" step="0.01" required/><br/>
        <button type="submit">Ajouter</button>
    </form>
    
    <h3>Liste des produits</h3>
    <table>
        <tr>
            <th>Référence</th>
            <th>Nom</th>
            <th>Stock</th>
            <th>Action</th>
        </tr>
        <c:forEach var="product" items="${products}">
            <tr>
                <td>${product.ref}</td>
                <td>${product.name}</td>
                <td>${product.stock}</td>
                <td>
                    <form action="products/delete" method="post" style="display:inline;">
                        <input type="hidden" name="ref" value="${product.ref}"/>
                        <button type="submit" onclick="return confirm('Êtes-vous sûr?')">Supprimer</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
