<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
    <title>Erreur - Application</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            text-align: center;
            padding: 50px;
            background-color: #f4f4f4;
        }
        .error-container {
            background-color: white;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
            display: inline-block;
            max-width: 600px;
        }
        h1 { color: #e74c3c; margin: 0; }
        h2 { color: #333; margin: 20px 0; }
        p { color: #666; margin: 20px 0; text-align: left; }
        .error-details {
            background-color: #f9f9f9;
            padding: 15px;
            border-radius: 5px;
            margin: 20px 0;
            text-align: left;
            font-family: monospace;
            font-size: 12px;
            overflow-x: auto;
        }
        a {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 20px;
            background-color: #4CAF50;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
        a:hover { background-color: #45a049; }
    </style>
</head>
<body>
    <div class="error-container">
        <h1>Erreur</h1>
        <h2>Une erreur s'est produite</h2>
        <p>Une exception a été levée lors du traitement de votre requête.</p>
        <% if (exception != null) { %>
            <div class="error-details">
                <strong>Type:</strong> <%= exception.getClass().getName() %><br/>
                <strong>Message:</strong> <%= exception.getMessage() %><br/>
                <% if (exception.getCause() != null) { %>
                    <strong>Cause:</strong> <%= exception.getCause().getMessage() %><br/>
                <% } %>
            </div>
        <% } %>
        <a href="index.jsp">Retour à l'accueil</a>
    </div>
</body>
</html>
