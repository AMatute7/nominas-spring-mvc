<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Alta de empleado"/>
<%@ include file="cabecera.jspf" %>

<c:if test="${not empty error}">
    <p class="error"><c:out value="${error}"/></p>
</c:if>

<form method="post" action="${pageContext.request.contextPath}/empleados">
    <label>Nombre
        <input type="text" name="nombre" value="<c:out value='${param.nombre}'/>" required>
    </label>
    <label>DNI
        <input type="text" name="dni" value="<c:out value='${param.dni}'/>" maxlength="9" required>
    </label>
    <label>Sexo
        <select name="sexo">
            <option value="M">M</option>
            <option value="F">F</option>
        </select>
    </label>
    <label>Categoría (1-10)
        <input type="number" name="categoria" min="1" max="10" value="1" required>
    </label>
    <label>Años trabajados
        <input type="number" name="anyos" min="0" value="0" required>
    </label>

    <p><button type="submit">Guardar</button></p>
</form>

</body>
</html>
