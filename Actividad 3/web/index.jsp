<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    // ====================================================================
    // 1. VERIFICAR ATRIBUTOS DE SESIÓN
    // --------------------------------------------------------------------
    // Se intenta recuperar el nombre del usuario guardado previamente como
    // atributo de sesión. Si no existe todavía, el formulario pedirá el
    // nombre; si ya existe, se mostrará un saludo personalizado.
    // ====================================================================
    String nombreSesion = (String) session.getAttribute("nombre");
    boolean haySesion = (nombreSesion != null && !nombreSesion.isEmpty());

    // ====================================================================
    // 2. VERIFICAR COOKIES
    // --------------------------------------------------------------------
    // Se recorren las cookies de la petición para recuperar los datos del
    // último triángulo calculado (base, altura, área y perímetro).
    // ====================================================================
    String cBase = null, cAltura = null, cArea = null, cPerimetro = null;
    Cookie[] cookies = request.getCookies();
    if (cookies != null) {
        for (Cookie c : cookies) {
            switch (c.getName()) {
                case "base":      cBase = c.getValue();      break;
                case "altura":    cAltura = c.getValue();    break;
                case "area":      cArea = c.getValue();      break;
                case "perimetro": cPerimetro = c.getValue(); break;
            }
        }
    }
    // Solo se considera que hay datos previos si la cookie del área existe.
    boolean hayCookies = (cArea != null);
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Triángulo Equilátero</title>
    </head>
    <body>
        <h1>Cálculo de un Triángulo Equilátero</h1>

        <%-- Bloque del saludo según los atributos de sesión --%>
        <% if (haySesion) { %>
            <h2>¡Hola de nuevo, <%= nombreSesion %>! Qué gusto verte otra vez.</h2>
        <% } else { %>
            <p>Parece que es tu primera visita. Por favor escribe tu nombre para comenzar.</p>
        <% } %>

        <%-- Bloque que muestra el último triángulo guardado en cookies --%>
        <% if (hayCookies) { %>
            <h3>Último triángulo calculado (recuperado de las cookies):</h3>
            <ul>
                <li>Base: <%= cBase %></li>
                <li>Altura: <%= cAltura %></li>
                <li>Área: <%= cArea %></li>
                <li>Perímetro: <%= cPerimetro %></li>
            </ul>
        <% } %>

        <%-- Formulario conservado del tema 4: pide base y altura.
             Ahora envía los datos al servlet en lugar de a la JSP.
             Si aún no hay nombre en sesión, también se solicita el nombre. --%>
        <form action="TrianguloServlet" method="post">
            <% if (!haySesion) { %>
                <label for="nombre">Tu nombre:</label>
                <input type="text" name="nombre" id="nombre" required><br><br>
            <% } %>

            <label for="base">Base (b):</label>
            <input type="number" step="any" name="base" id="base" required><br><br>

            <label for="altura">Altura (h):</label>
            <input type="number" step="any" name="altura" id="altura" required><br><br>

            <input type="submit" value="Calcular">
        </form>
    </body>
</html>
