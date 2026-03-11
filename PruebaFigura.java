/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package paquete;

/**
 *
 * @author Supre
 */
public class PruebaFigura {

    private int opcion;

    private static final String PEDIR_BASE = "Introduce base";
    private static final String PEDIR_ALTURA = "Introduce altura";

    public static void main(String[] args) {

        PruebaFigura programa = new PruebaFigura();

        switch (programa.opcion) {

            case 1:
                programa.procesarTriangulo();
                break;

            case 2:
                programa.procesarRectangulo();
                break;

            case 3:
                programa.procesarCuadrado();
                break;
        }
    }

    private void procesarTriangulo() {

    }

    private void procesarRectangulo() {

    }

    private void procesarCuadrado() {

    }
}
