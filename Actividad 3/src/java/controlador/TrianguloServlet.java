package controlador;

import java.io.IOException;
import modelo.Triangulo;

// Importaciones de la API jakarta.servlet (Tomcat 10 / Jakarta EE 10).
// En versiones anteriores de Tomcat (9 o menores) estos paquetes serían javax.servlet.
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet controlador de la aplicación (capa de control del patrón MVC).
 *
 * Recibe los datos del formulario del index, manda llamar a la clase Triangulo
 * para realizar los cálculos y, además:
 *   1) Guarda el nombre del usuario en un ATRIBUTO DE SESIÓN.
 *   2) Guarda los resultados de los cálculos en COOKIES, para poder mostrar
 *      al usuario el último triángulo calculado aunque cambie de página o
 *      vuelva a entrar más tarde.
 *
 * Finalmente reenvía (forward) la petición a resultado.jsp, que únicamente
 * se encarga de mostrar los valores ya calculados.
 */
@WebServlet(name = "TrianguloServlet", urlPatterns = {"/TrianguloServlet"})
public class TrianguloServlet extends HttpServlet {

    /**
     * Procesa la petición sin importar si llega por GET o por POST.
     * Centralizar la lógica aquí evita duplicar código entre doGet y doPost.
     */
    protected void procesar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // --- 1. Obtener y guardar el nombre del usuario en la sesión ---------
        // Se recupera la sesión actual (o se crea una nueva si no existe).
        HttpSession sesion = request.getSession();

        // El nombre puede venir del formulario (primera vez) o ya estar guardado
        // en la sesión (visitas posteriores).
        String nombre = request.getParameter("nombre");
        if (nombre != null && !nombre.trim().isEmpty()) {
            // Si el usuario escribió un nombre, lo guardamos como atributo de sesión.
            sesion.setAttribute("nombre", nombre.trim());
        }

        // --- 2. Realizar los cálculos con la clase del modelo ----------------
        // Se leen la base y la altura enviadas desde el formulario del index.
        double base = Double.parseDouble(request.getParameter("base"));
        double altura = Double.parseDouble(request.getParameter("altura"));

        // El servlet NO calcula por su cuenta: delega la lógica en la clase Triangulo.
        Triangulo triangulo = new Triangulo(base, altura);
        double area = triangulo.calcularArea();
        double perimetro = triangulo.calcularPerimetro();

        // --- 3. Guardar los resultados en cookies ----------------------------
        // Las cookies almacenan únicamente texto, por eso convertimos los
        // números a String. Se define un tiempo de vida de un día (60*60*24 s)
        // para que el último triángulo siga disponible al volver a entrar.
        agregarCookie(response, "base", String.valueOf(base));
        agregarCookie(response, "altura", String.valueOf(altura));
        agregarCookie(response, "area", String.valueOf(area));
        agregarCookie(response, "perimetro", String.valueOf(perimetro));

        // --- 4. Enviar los resultados a la JSP -------------------------------
        // Los resultados se colocan como atributos de la petición para que
        // resultado.jsp solo los muestre, sin volver a usar la clase Triangulo.
        request.setAttribute("base", base);
        request.setAttribute("altura", altura);
        request.setAttribute("area", area);
        request.setAttribute("perimetro", perimetro);

        // Forward del control a la vista (resultado.jsp).
        request.getRequestDispatcher("resultado.jsp").forward(request, response);
    }

    /**
     * Método auxiliar para crear una cookie con su tiempo de vida y ruta,
     * evitando repetir el mismo código cuatro veces.
     */
    private void agregarCookie(HttpServletResponse response, String nombre, String valor) {
        Cookie cookie = new Cookie(nombre, valor);
        cookie.setMaxAge(60 * 60 * 24); // 1 día de duración
        cookie.setPath("/");            // disponible en toda la aplicación
        response.addCookie(cookie);
    }

    // El formulario del index puede enviar por GET o por POST; ambos casos
    // se atienden con la misma lógica.
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        procesar(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        procesar(request, response);
    }
}
