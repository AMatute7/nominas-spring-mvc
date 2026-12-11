<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Listado de empleados"/>
<%@ include file="cabecera.jspf" %>

<form method="get" action="${pageContext.request.contextPath}/empleados" class="buscador">
    <label>Buscar por DNI
        <input type="text" name="dni" value="<c:out value='${param.dni}'/>" maxlength="9">
    </label>
    <p>
        <button type="submit">Buscar</button>
        <c:if test="${not empty param.dni}">
            <a href="${pageContext.request.contextPath}/empleados">Ver todos</a>
        </c:if>
    </p>
</form>

<c:choose>
    <c:when test="${empty empleados}">
        <p>No hay empleados<c:if test="${not empty param.dni}"> con ese DNI</c:if>.</p>
    </c:when>
    <c:otherwise>
        <table>
            <tr>
                <th>DNI</th><th>Nombre</th><th>Sexo</th>
                <th>Categoría</th><th>Años</th><th>Sueldo</th><th>Acciones</th>
            </tr>
            <c:forEach var="e" items="${empleados}">
                <tr>
                    <td><c:out value="${e.dni}"/></td>
                    <td><c:out value="${e.nombre}"/></td>
                    <td><c:out value="${e.sexo}"/></td>
                    <td>${e.categoria}</td>
                    <td>${e.anyos}</td>
                    <td>${e.sueldo} €</td>
                    <td class="acciones">
                        <a href="${pageContext.request.contextPath}/empleados/<c:out value='${e.dni}'/>/modificar">Modificar</a>
                        <form method="post" action="${pageContext.request.contextPath}/empleados/<c:out value='${e.dni}'/>/baja"
                              onsubmit="return confirm('¿Seguro que quieres borrar a este empleado?');">
                            <button type="submit" class="peligro">Borrar</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:otherwise>
</c:choose>

</body>
</html>
