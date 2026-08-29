<%-- src/main/webapp/views/common/navbar.jsp --%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<nav class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/index.jsp">Gestion Affectations</a>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/employes">Employés</a>
        <a href="${pageContext.request.contextPath}/lieux">Lieux</a>
        <a href="${pageContext.request.contextPath}/affectations">Affectations</a>
    </div>
</nav>
<c:if test="${not empty sessionScope.success}">
    <div class="alert alert-success">
        ${sessionScope.success}
        <c:remove var="success" scope="session"/>
    </div>
</c:if>
<c:if test="${not empty error}">
    <div class="alert alert-error">${error}</div>
</c:if>
