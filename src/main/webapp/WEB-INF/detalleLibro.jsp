<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Países</title>
        <link rel="stylesheet" href="/css/style.css">
    </head>
    <body>

        <div class="volver">
            <a href="/libros">Volver</a>
        </div>


        <c:if test="${not empty mensaje}">
          <div class= "mensaje">
            <p>${mensaje}</p>
        </div>
        </c:if>
    

        <div class= "detalle">

        <c:if test="${not empty nombre}">
            <h1>Libro: ${nombreLibro}</h1>

            <div>
                <p>Autor: ${nombreAutor}</p>
            </div>
        </c:if>
        </div>

       
    </body>
</html>