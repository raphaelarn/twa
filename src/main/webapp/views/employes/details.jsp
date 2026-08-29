<%-- src/main/webapp/views/employes/details.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Détails employé</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<%@ include file="/views/common/navbar.jsp" %>

<div class="container">
    <h2>Détails de l'employé</h2>
    <div class="details-card">
        <p><strong>Code :</strong> ${employe.codeemp}</p>
        <p><strong>Nom :</strong> ${employe.nom}</p>
        <p><strong>Prénom :</strong> ${employe.prenom}</p>
        <p><strong>Poste :</strong> ${employe.poste}</p>
    </div>
    <a class="btn" href="${pageContext.request.contextPath}/employes">Retour à la liste</a>
</div>
</body>
</html>
