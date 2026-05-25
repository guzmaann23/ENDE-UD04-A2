package figuras;

import java.awt.Color;

/**
 * Representa un triángulo definido por la longitud de sus tres lados,
 * además de su centro y color heredados de {@link Figura}.
 * 
 * El área se calcula mediante la fórmula de Herón.
 * 
 * @author guzmanss
 * @version 1.0
 */
public class Triangulo extends Figura {
    private double lado1;
    private double lado2;
    private double lado3;

    /**
     * Crea un triángulo a partir de su centro, color y longitudes de sus lados.
     * 
     * @param x      coordenada x del centro
     * @param y      coordenada y del centro
     * @param color  color del triángulo
     * @param lado1  longitud del primer lado
     * @param lado2  longitud del segundo lado
     * @param lado3  longitud del tercer lado
     */
    public Triangulo(double x, double y, Color color, double lado1, double lado2, double lado3) {
        super(x, y, color);
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    /**
     * Devuelve la longitud del primer lado.
     * 
     * @return longitud del lado 1
     */
    public double getLado1() {
        return lado1;
    }

    /**
     * Devuelve la longitud del segundo lado.
     * 
     * @return longitud del lado 2
     */
    public double getLado2() {
        return lado2;
    }

    /**
     * Devuelve la longitud del tercer lado.
     * 
     * @return longitud del lado 3
     */
    public double getLado3() {
        return lado3;
    }

    /**
     * Modifica la longitud del primer lado.
     * 
     * @param lado1 nueva longitud del lado 1
     */
    public void setLado1(double lado1) {
        this.lado1 = lado1;
    }

    /**
     * Modifica la longitud del segundo lado.
     * 
     * @param lado2 nueva longitud del lado 2
     */
    public void setLado2(double lado2) {
        this.lado2 = lado2;
    }

    /**
     * Modifica la longitud del tercer lado.
     * 
     * @param lado3 nueva longitud del lado 3
     */
    public void setLado3(double lado3) {
        this.lado3 = lado3;
    }

    /**
     * Calcula el perímetro del triángulo.
     * 
     * @return perímetro del triángulo
     */
    public double perimetro() {
        return lado1 + lado2 + lado3;
    }

    /**
     * Calcula el área del triángulo usando la fórmula de Herón.
     * 
     * @return área del triángulo
     */
    public double area() {
        double sp = perimetro() / 2;
        return Math.sqrt(sp * (sp - lado1) * (sp - lado2) * (sp - lado3));
    }
}
