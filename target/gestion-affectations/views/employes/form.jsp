<%-- src/main/webapp/views/employes/form.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>${empty employe ? 'Ajouter' : 'Modifier'} un employé</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<%@ include file="/views/common/navbar.jsp" %>

<div class="container">
    <h2>${empty employe ? 'Ajouter un employé' : 'Modifier l\'employé'}</h2>

    <form class="form" method="post" action="${pageContext.request.contextPath}/employes">
        <input type="hidden" name="action" value="${empty employe ? 'create' : 'update'}">
        <c:if test="${not empty employe}">
            <input type="hidden" name="codeemp" value="${employe.codeemp}">
        </c:if>

        <label>Nom</label>
        <input type="text" name="nom" value="${employe.nom}" required>

        <label>Prénom</label>
        <input type="text" name="prenom" value="${employe.prenom}" required>

        <label>Poste</label>
        <input type="text" name="poste" value="${employe.poste}" required>

        <div class="form-actions">
            <button type="submit" class="btn btn-primary">Enregistrer</button>
            <a class="btn" href="${pageContext.request.contextPath}/employes">Annuler</a>
        </div>
    </form>
</div>
</body>
</html>
