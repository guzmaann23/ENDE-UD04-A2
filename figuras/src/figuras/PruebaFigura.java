package figuras;

import java.util.Scanner;
import java.awt.Color;

/**
 * Clase de prueba para crear figuras geométricas (triángulo, rectángulo
 * y cuadrado) a partir de datos introducidos por teclado y mostrar
 * su perímetro y área.
 * 
 * Contiene un menú interactivo en consola.
 * 
 * @author guzmanss
 * @version 1.0
 */
public class PruebaFigura {
    
    private static final String MENU_TRIANGULO = "1) Triángulo";
    private static final String MENU_RECTANGULO = "2) Rectángulo";
    private static final String MENU_CUADRADO = "3) Cuadrado";
    private static final String MENU_SALIR = "4) salir";
    
    private static final String MENSAJE_OPCION = "Introduzca una opción (1-4)";
    private static final String MENSAJE_ERROR = "Debes introducir un numero entre 1 y 4";
    private static int opcion;
    
    /**
     * Método principal. Muestra un menú para crear diferentes figuras
     * y calcula su perímetro y área.
     * 
     * @param args argumentos de la línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        do {
            opcion = mostrarMenu();
            if (opcion != 4) {
                System.out.print("Introduzca la coordenada x del centro: ");
                double x = teclado.nextDouble();
                System.out.print("Introduzca la coordenada y del centro: ");
                double y = teclado.nextDouble();
                switch (opcion) {
                case 1:
                    procesarTriangulo(teclado, x, y);
                    break;
                case 2:
                    procesarRectangulo(teclado, x, y);
                    break;
                case 3:
                    procesarCuadrado(teclado, x, y);
                    break;
                default:
                    break;
                }
            }
        } while (opcion != 4);
        teclado.close();
    }

    /**
     * Pide los datos de un cuadrado por teclado, crea el objeto correspondiente
     * y muestra su perímetro y área.
     * 
     * @param teclado scanner para leer datos del usuario
     * @param x       coordenada x del centro del cuadrado
     * @param y       coordenada y del centro del cuadrado
     */
    private static void procesarCuadrado(Scanner teclado, double x, double y) {
        System.out.print("Introduzca el lado del cuadrado: ");
        double lado = teclado.nextDouble();
        Cuadrado c = new Cuadrado(x, y, Color.red, lado);
        System.out.println("El perímetro es " + c.perimetro());
        System.out.println("El área es " + c.area());
    }

    /**
     * Pide los datos de un rectángulo por teclado, crea el objeto correspondiente
     * y muestra su perímetro y área.
     * 
     * @param teclado scanner para leer datos del usuario
     * @param x       coordenada x del centro del rectángulo
     * @param y       coordenada y del centro del rectángulo
     */
    private static void procesarRectangulo(Scanner teclado, double x, double y) {
        System.out.print("Introduzca la base del rectángulo: ");
        double base = teclado.nextDouble();
        System.out.print("Introduzca la altura del rectángulo: ");
        double altura = teclado.nextDouble();
        Rectangulo r = new Rectangulo(x, y, Color.red, base, altura);
        System.out.println("El perímetro es " + r.perimetro());
        System.out.println("El área es " + r.area());
    }

    /**
     * Pide los datos de un triángulo por teclado, crea el objeto correspondiente
     * y muestra su perímetro y área.
     * 
     * @param teclado scanner para leer datos del usuario
     * @param x       coordenada x del centro del triángulo
     * @param y       coordenada y del centro del triángulo
     */
    private static void procesarTriangulo(Scanner teclado, double x, double y) {
        System.out.print("Introduzca el lado 1 del triángulo: ");
        double lado1 = teclado.nextDouble();
        System.out.print("Introduzca el lado 2 del triángulo: ");
        double lado2 = teclado.nextDouble();
        System.out.print("Introduzca el lado 3 del triángulo: ");
        double lado3 = teclado.nextDouble();
        Triangulo t = new Triangulo(x, y, Color.red, lado1, lado2, lado3);
        System.out.println("El perímetro es " + t.perimetro());
        System.out.println("El área es " + t.area());
    }

    /**
     * Muestra el menú de opciones por pantalla y solicita una opción válida
     * al usuario.
     * 
     * @return opción elegida por el usuario (entre 1 y 4)
     */
    public static int mostrarMenu() {
        int opcion;
        System.out.println(MENU_TRIANGULO);
        System.out.println(MENU_RECTANGULO);
        System.out.println(MENU_CUADRADO);
        System.out.println(MENU_SALIR);
        Scanner teclado = new Scanner(System.in);
        do {
            System.out.print(MENSAJE_OPCION + ": ");
            opcion = teclado.nextInt();
            if (opcion < 1 || opcion > 4)
                System.out.println(MENSAJE_ERROR);
        } while (opcion < 1 || opcion > 4);
        return opcion;
    }
}
