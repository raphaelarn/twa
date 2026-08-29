<%-- src/main/webapp/views/lieux/form.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>${empty lieu ? 'Ajouter' : 'Modifier'} un lieu</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<%@ include file="/views/common/navbar.jsp" %>

<div class="container">
    <h2>${empty lieu ? 'Ajouter un lieu' : 'Modifier le lieu'}</h2>

    <form class="form" method="post" action="${pageContext.request.contextPath}/lieux">
        <input type="hidden" name="action" value="${empty lieu ? 'create' : 'update'}">
        <c:if test="${not empty lieu}">
            <input type="hidden" name="codelieu" value="${lieu.codelieu}">
        </c:if>

        <label>Désignation</label>
        <input type="text" name="designation" value="${lieu.designation}" required>

        <label>Province</label>
        <input type="text" name="province" value="${lieu.province}" required>

        <div class="form-actions">
            <button type="submit" class="btn btn-primary">Enregistrer</button>
            <a class="btn" href="${pageContext.request.contextPath}/lieux">Annuler</a>
        </div>
    </form>
</div>
</body>
</html>
