<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.Triangulo"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Resultado</title>
    </head>
    <body>
        <h1>Resultados del Triángulo Equilátero</h1>
        <%
            // Recibir los datos del formulario
            double base = Double.parseDouble(request.getParameter("base"));
            double altura = Double.parseDouble(request.getParameter("altura"));

            // Invocar la clase Triangulo
            Triangulo triangulo = new Triangulo(base, altura);

            // Efectuar los cálculos
            double area = triangulo.calcularArea();
            double perimetro = triangulo.calcularPerimetro();
        %>
        <p>Base ingresada: <%= base %></p>
        <p>Altura ingresada: <%= altura %></p>
        <p><strong>Área:</strong> <%= area %></p>
        <p><strong>Perímetro:</strong> <%= perimetro %></p>
        <br>
        <a href="index.html">Volver</a>
    </body>
</html>