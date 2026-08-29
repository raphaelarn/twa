<%-- src/main/webapp/views/employes/list.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Employés</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<%@ include file="/views/common/navbar.jsp" %>

<div class="container">
    <div class="page-header">
        <h2>Employés</h2>
        <a class="btn btn-primary" href="${pageContext.request.contextPath}/employes?action=new">+ Ajouter un employé</a>
    </div>

    <form class="search-bar" action="${pageContext.request.contextPath}/employes" method="get">
        <input type="hidden" name="action" value="search">
        <input type="text" name="search" placeholder="Rechercher par code ou nom" value="${search}">
        <button type="submit" class="btn">Rechercher</button>
    </form>

    <table class="data-table">
        <thead>
        <tr>
            <th>Code</th>
            <th>Nom</th>
            <th>Prénom</th>
            <th>Poste</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="e" items="${employes}">
            <tr>
                <td>${e.codeemp}</td>
                <td>${e.nom}</td>
                <td>${e.prenom}</td>
                <td>${e.poste}</td>
                <td class="actions">
                    <a href="${pageContext.request.contextPath}/employes?action=details&amp;id=${e.codeemp}">Voir</a>
                    <a href="${pageContext.request.contextPath}/employes?action=edit&amp;id=${e.codeemp}">Modifier</a>
                    <a href="${pageContext.request.contextPath}/employes?action=delete&amp;id=${e.codeemp}"
                       onclick="return confirm('Supprimer cet employé ?');" class="danger">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty employes}">
            <tr><td colspan="5" class="empty">Aucun employé trouvé</td></tr>
        </c:if>
        </tbody>
    </table>
</div>
</body>
</html>
