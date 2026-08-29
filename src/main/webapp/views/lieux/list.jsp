<%-- src/main/webapp/views/lieux/list.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Lieux</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<%@ include file="/views/common/navbar.jsp" %>

<div class="container">
    <div class="page-header">
        <h2>Lieux</h2>
        <a class="btn btn-primary" href="${pageContext.request.contextPath}/lieux?action=new">+ Ajouter un lieu</a>
    </div>

    <table class="data-table">
        <thead>
        <tr>
            <th>Code</th>
            <th>Désignation</th>
            <th>Province</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="l" items="${lieux}">
            <tr>
                <td>${l.codelieu}</td>
                <td>${l.designation}</td>
                <td>${l.province}</td>
                <td class="actions">
                    <a href="${pageContext.request.contextPath}/lieux?action=edit&amp;id=${l.codelieu}">Modifier</a>
                    <a href="${pageContext.request.contextPath}/lieux?action=delete&amp;id=${l.codelieu}"
                       onclick="return confirm('Supprimer ce lieu ?');" class="danger">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty lieux}">
            <tr><td colspan="4" class="empty">Aucun lieu trouvé</td></tr>
        </c:if>
        </tbody>
    </table>
</div>
</body>
</html>
