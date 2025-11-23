<%@ page contentType="text/html;charset=UTF-8" language="java"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Inicio de Sesión</title>
        <link rel="stylesheet" href="/css/style.css">
    </head>
    <body>
     <div class="volver">
            <a href="/libros">Volver</a>
        </div>
        <div class="titulo">
        <h2>Agregar Libro</h2>
        </div>
        <form action="/procesa/libro" method="POST">
            <label for="nombreLibro">Nombre Libro:</label>
            <input type="text" name="nombreLibro">

            <label for="nombreAutor">Autor Libro:</label>
            <input type="text" name="nombreAutor">
    
            <input type="submit" value="Agregar">
        </form>
    </body>
</html>