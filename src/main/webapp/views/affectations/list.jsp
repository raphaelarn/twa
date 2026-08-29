<%-- src/main/webapp/views/affectations/list.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Affectations</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<%@ include file="/views/common/navbar.jsp" %>

<div class="container">
    <div class="page-header">
        <h2>Affectations</h2>
        <a class="btn btn-primary" href="${pageContext.request.contextPath}/affectations?action=new">+ Créer une affectation</a>
    </div>

    <table class="data-table">
        <thead>
        <tr>
            <th>Employé</th>
            <th>Lieu</th>
            <th>Province</th>
            <th>Poste</th>
            <th>Date</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="a" items="${affectations}">
            <tr>
                <td>${a.employe.nom} ${a.employe.prenom}</td>
                <td>${a.lieu.designation}</td>
                <td>${a.lieu.province}</td>
                <td>${a.employe.poste}</td>
                <td>${a.date}</td>
                <td class="actions">
                    <a href="${pageContext.request.contextPath}/affectations?action=delete&amp;codeemp=${a.employe.codeemp}&amp;codelieu=${a.lieu.codelieu}&amp;date=${a.date}"
                       onclick="return confirm('Supprimer cette affectation ?');" class="danger">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty affectations}">
            <tr><td colspan="6" class="empty">Aucune affectation trouvée</td></tr>
        </c:if>
        </tbody>
    </table>
</div>
</body>
</html>
