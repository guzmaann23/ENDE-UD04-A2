/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a04y05_Herencia;

/**
 *
 * @author Supre
 */
public class Piano extends Instrumento {

    @Override
    public void interpretar() {
        System.out.println("Piano interpretando:");

        for (Nota n : melodia) {
            System.out.print(n + " ");
        }

        System.out.println();
    }
}
