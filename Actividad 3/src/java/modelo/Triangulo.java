package modelo;

/**
 * Clase del modelo que representa un triángulo equilátero.
 *
 * Conserva la misma responsabilidad que en la actividad anterior: encapsular
 * los datos del triángulo (base y altura) y la lógica de los cálculos
 * geométricos. De esta forma la lógica de negocio queda separada de la capa
 * de presentación (JSP) y de la capa de control (servlet).
 */
public class Triangulo {

    // Atributos que definen al triángulo.
    private double base;
    private double altura;

    /**
     * Constructor vacío. Necesario para poder crear el objeto y asignar los
     * valores después mediante los métodos set.
     */
    public Triangulo() {
    }

    /**
     * Constructor que recibe directamente la base y la altura, evitando tener
     * que llamar a los métodos set por separado.
     */
    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    // Métodos de acceso (getters y setters) para encapsular los atributos.
    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    /**
     * Calcula el área del triángulo.
     * Fórmula: Área = (base * altura) / 2
     */
    public double calcularArea() {
        return (base * altura) / 2;
    }

    /**
     * Calcula el perímetro de un triángulo equilátero.
     * Al tener sus tres lados iguales: Perímetro = 3 * base
     */
    public double calcularPerimetro() {
        return 3 * base;
    }
}
