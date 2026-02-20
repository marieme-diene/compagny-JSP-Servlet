<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Gestion des Ventes</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        table { width: 100%; border-collapse: collapse; margin: 20px 0; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #FF9800; color: white; }
        tr:nth-child(even) { background-color: #f2f2f2; }
        form { margin: 20px 0; padding: 20px; border: 1px solid #ddd; border-radius: 5px; }
        input[type="text"], input[type="number"], select { width: 200px; padding: 5px; margin: 5px; }
        input[type="date"] { width: 200px; padding: 5px; margin: 5px; }
        button { padding: 10px 20px; background-color: #FF9800; color: white; 
                border: none; border-radius: 5px; cursor: pointer; }
        button:hover { background-color: #e68900; }
        .error { color: red; margin: 10px 0; }
        .back { margin: 10px 0; }
    </style>
</head>
<body>
    <h2>Gestion des Ventes</h2>
    <a href="welcome" class="back">← Retour</a>
    
    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>
    
    <h3>Ajouter une vente</h3>
    <form action="sales/add" method="post">
        Date: <input type="date" name="dateP" required/><br/>
        Quantité: <input type="number" name="quantity" step="0.01" required/><br/>
        Produit: 
        <select name="productRef" required>
            <option value="">Sélectionner un produit</option>
            <c:forEach var="product" items="${products}">
                <option value="${product.ref}">${product.name} (${product.ref}) - Stock: ${product.stock}</option>
            </c:forEach>
        </select><br/>
        <button type="submit">Ajouter</button>
    </form>
    
    <h3>Liste des ventes</h3>
    <table>
        <tr>
            <th>ID</th>
            <th>Date</th>
            <th>Quantité</th>
            <th>Produit</th>
            <th>Action</th>
        </tr>
        <c:forEach var="sale" items="${sales}">
            <tr>
                <td>${sale.id}</td>
                <td><fmt:formatDate value="${sale.dateP}" pattern="yyyy-MM-dd"/></td>
                <td>${sale.quantity}</td>
                <td>${sale.productName} (${sale.productRef})</td>
                <td>
                    <form action="sales/delete" method="post" style="display:inline;">
                        <input type="hidden" name="id" value="${sale.id}"/>
                        <button type="submit" onclick="return confirm('Êtes-vous sûr?')">Supprimer</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
