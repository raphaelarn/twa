<%-- src/main/webapp/views/affectations/form.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Créer une affectation</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<%@ include file="/views/common/navbar.jsp" %>

<div class="container">
    <h2>Créer une affectation</h2>

    <form class="form" method="post" action="${pageContext.request.contextPath}/affectations">
        <label>Employé</label>
        <select name="codeemp" required>
            <option value="">-- Choisir un employé --</option>
            <c:forEach var="e" items="${employes}">
                <option value="${e.codeemp}">${e.nom} ${e.prenom}</option>
            </c:forEach>
        </select>

        <label>Lieu</label>
        <select name="codelieu" required>
            <option value="">-- Choisir un lieu --</option>
            <c:forEach var="l" items="${lieux}">
                <option value="${l.codelieu}">${l.designation} (${l.province})</option>
            </c:forEach>
        </select>

        <label>Date</label>
        <input type="date" name="date" required>

        <div class="form-actions">
            <button type="submit" class="btn btn-primary">Créer l'affectation</button>
            <a class="btn" href="${pageContext.request.contextPath}/affectations">Annuler</a>
        </div>
    </form>
</div>
</body>
</html>
