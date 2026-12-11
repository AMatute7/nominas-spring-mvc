<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Se ha producido un error"/>
<%@ include file="cabecera.jspf" %>

<p class="error"><c:out value="${error}"/></p>

</body>
</html>

