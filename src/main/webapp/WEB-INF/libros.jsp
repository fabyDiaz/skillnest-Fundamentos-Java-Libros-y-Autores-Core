<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Videojuegos</title>
        <link rel="stylesheet" href="/css/style.css">
    </head>
    <body>
        <div class="nav">
            <a href="/libros/formulario">Agregar Libro</a>
        </div>
        <div class="content">
	        <div class="titulo">
	            <h1>Mis Libros</h1>
	        </div>
	        <div class="contenedorLibros">
	            <ul class="listaLibros">
		            <c:forEach var="libro" items="${listaLibros.keySet()}">
			            <li>
			                <a href="/libros/${libro}"><c:out value = "${libro}"/></a>
			            </li>
		            </c:forEach>
	            </ul>
	        </div>
        </div>
    </body>
</html>