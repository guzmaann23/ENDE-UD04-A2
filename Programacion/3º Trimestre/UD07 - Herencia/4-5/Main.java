/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a04y05_Herencia;

/**
 *
 * @author Supre
 */
public class Main {

    public static void main(String[] args) {

        Piano p = new Piano();

        p.add(Nota.DO);
        p.add(Nota.MI);
        p.add(Nota.SOL);
        p.add(Nota.DO);

        p.interpretar();
    }
}
