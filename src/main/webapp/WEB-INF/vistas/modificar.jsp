<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Modificar empleado"/>
<%@ include file="cabecera.jspf" %>

<c:if test="${not empty error}">
    <p class="error"><c:out value="${error}"/></p>
</c:if>

<%-- Valores: lo enviado en el formulario si lo hay (tras un error), si no los de la BD --%>
<c:set var="vNombre" value="${not empty param.nombre ? param.nombre : empleado.nombre}"/>
<c:set var="vSexo" value="${not empty param.sexo ? param.sexo : empleado.sexo}"/>
<c:set var="vCategoria" value="${not empty param.categoria ? param.categoria : empleado.categoria}"/>
<c:set var="vAnyos" value="${not empty param.anyos ? param.anyos : empleado.anyos}"/>

<form method="post" action="${pageContext.request.contextPath}/empleados/<c:out value='${empleado.dni}'/>/modificar">

    <label>DNI (no se puede cambiar)
        <input type="text" value="<c:out value='${empleado.dni}'/>" disabled>
    </label>
    <label>Nombre
        <input type="text" name="nombre" value="<c:out value='${vNombre}'/>" required>
    </label>
    <label>Sexo
        <select name="sexo">
            <option value="M" ${vSexo == 'M' ? 'selected' : ''}>M</option>
            <option value="F" ${vSexo == 'F' ? 'selected' : ''}>F</option>
        </select>
    </label>
    <label>Categoría (1-10)
        <input type="number" name="categoria" min="1" max="10" value="<c:out value='${vCategoria}'/>" required>
    </label>
    <label>Años trabajados
        <input type="number" name="anyos" min="0" value="<c:out value='${vAnyos}'/>" required>
    </label>

    <p>
        <button type="submit">Guardar cambios</button>
        <a href="${pageContext.request.contextPath}/empleados">Cancelar</a>
    </p>
</form>

</body>
</html>
