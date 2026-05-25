package figuras;

/**
 * Representa un punto en el plano cartesiano bidimensional.
 * 
 * @author guzmanss
 * @version 1.0
 */
public class Punto {
    private double x;
    private double y;

    /**
     * Crea un punto en el origen de coordenadas (0,0).
     */
    public Punto() {
        x = 0;
        y = 0;
    }

    /**
     * Crea un punto con las coordenadas indicadas.
     * 
     * @param x coordenada x
     * @param y coordenada y
     */
    public Punto(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Crea un nuevo punto copiando las coordenadas de otro punto.
     * 
     * @param p punto a copiar
     */
    public Punto(Punto p) {
        x = p.x;
        y = p.y;
    }

    /**
     * Devuelve la coordenada x del punto.
     * 
     * @return coordenada x
     */
    public double getX() {
        return x;
    }

    /**
     * Devuelve la coordenada y del punto.
     * 
     * @return coordenada y
     */
    public double getY() {
        return y;
    }

    /**
     * Modifica la coordenada x del punto.
     * 
     * @param x nueva coordenada x
     */
    public void setX(double x) {
        this.x = x;
    }

    /**
     * Modifica la coordenada y del punto.
     * 
     * @param y nueva coordenada y
     */
    public void setY(double y) {
        this.y = y;
    }

    /**
     * Calcula la distancia entre este punto y otro punto dado.
     * 
     * @param p punto con el que se calcula la distancia
     * @return distancia entre ambos puntos
     */
    public double distancia(Punto p) {
        return Math.sqrt(Math.pow(p.x - this.x, 2) + Math.pow(p.y - this.y, 2));
    }

    /**
     * Devuelve el punto simétrico respecto al eje Y (cambia el signo de x).
     * 
     * @return nuevo punto simétrico
     */
    public Punto simétrico() {
        Punto nuevoP = new Punto(this.x * -1, this.y);
        return nuevoP;
    }

    /**
     * Compara este punto con otro, comprobando si tienen las mismas coordenadas.
     * 
     * @param p punto con el que se compara
     * @return true si ambos puntos tienen las mismas coordenadas, false en caso contrario
     */
    public boolean compara(Punto p) {
        if (p.x == x && p.y == y)
            return true;
        else
            return false;
    }

    /**
     * Devuelve una representación en forma de cadena del punto.
     * 
     * @return cadena con el formato "(x,y)"
     */
    public String toString() {
        return "(" + getX() + "," + getY() + ")";
    }
}
