<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Consultar sueldo"/>
<%@ include file="cabecera.jspf" %>

<form method="get" action="${pageContext.request.contextPath}/empleados/consulta">
    <label>DNI del empleado
        <input type="text" name="dni" value="<c:out value='${param.dni}'/>" required>
    </label>
    <p><button type="submit">Buscar</button></p>
</form>

<c:if test="${not empty error}">
    <p class="error"><c:out value="${error}"/></p>
</c:if>

<c:if test="${not empty resultado}">
    <table>
        <tr><th>Nombre</th><td><c:out value="${resultado.nombre}"/></td></tr>
        <tr><th>DNI</th><td><c:out value="${resultado.dni}"/></td></tr>
        <tr><th>Categoría</th><td>${resultado.categoria}</td></tr>
        <tr><th>Años trabajados</th><td>${resultado.anyos}</td></tr>
        <tr><th>Sueldo</th><td>${resultado.sueldo} €</td></tr>
    </table>
</c:if>

</body>
</html>
