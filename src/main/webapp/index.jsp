<%-- src/main/webapp/index.jsp --%> <%@ page
contentType="text/html;charset=UTF-8" language="java" %> <%@ taglib prefix="c"
uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
  <head>
    <meta charset="UTF-8" />
    <title>Gestion des Affectations des Employés</title>
    <link
      rel="stylesheet"
      href="${pageContext.request.contextPath}/assets/css/style.css"
    />
  </head>
  <body>
    <%@ include file="/views/common/navbar.jsp" %>

    <div class="container">
      <div class="hero">
        <h1>GESTION DES AFFECTATIONS DES EMPLOYÉS</h1>
        <p class="subtitle">
          Suivi des employés, des lieux et de leurs affectations
        </p>
      </div>

      <div class="dashboard">
        <a class="stat-card" href="${pageContext.request.contextPath}/employes">
          <span class="stat-label">Employés</span>
          <span class="stat-action">Gérer les employés →</span>
        </a>
        <a class="stat-card" href="${pageContext.request.contextPath}/lieux">
          <span class="stat-label">Lieux</span>
          <span class="stat-action">Gérer les lieux →</span>
        </a>
        <a
          class="stat-card"
          href="${pageContext.request.contextPath}/affectations"
        >
          <span class="stat-label">Affectations</span>
          <span class="stat-action">Gérer les affectations →</span>
        </a>
      </div>
    </div>
  </body>
</html>
