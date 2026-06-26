<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Resultado</title>
    </head>
    <body>
        <h1>Resultados del Triángulo Equilátero</h1>

        <%-- Esta página ya NO interactúa con la clase Triangulo ni hace cálculos.
             Únicamente muestra los valores que el servlet colocó como atributos
             de la petición. Se usa Expression Language (${...}) para leerlos. --%>

        <p>Base ingresada: ${base}</p>
        <p>Altura ingresada: ${altura}</p>
        <p><strong>Área:</strong> ${area}</p>
        <p><strong>Perímetro:</strong> ${perimetro}</p>
        <br>
        <%-- Al volver al index se mostrará el saludo (sesión) y este mismo
             resultado recuperado desde las cookies. --%>
        <a href="index.jsp">Volver al inicio</a>
    </body>
</html>
