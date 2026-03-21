/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a01_Herencia;

/**
 *
 * @author Supre
 */
public class Main {

    public static void main(String[] args) {

        // ===== PROBAR CLASE HORA =====
        Hora h1 = new Hora(10, 30);

        System.out.println("Hora inicial: " + h1);

        h1.inc(); // suma 1 minuto
        System.out.println("Después de inc(): " + h1);

        h1.setMinutos(45);
        h1.setHora(12);
        System.out.println("Hora modificada: " + h1);


        System.out.println("\n----- PRUEBA HoraExacta -----");

        // ===== PROBAR HORA EXACTA =====
        HoraExacta he1 = new HoraExacta(10, 30, 15);
        HoraExacta he2 = new HoraExacta(10, 30, 15);
        HoraExacta he3 = new HoraExacta(10, 30, 20);

        System.out.println("Hora exacta 1: " + he1);
        System.out.println("Hora exacta 2: " + he2);
        System.out.println("Hora exacta 3: " + he3);


        // probar incremento
        he1.inc();
        System.out.println("Después de inc(): " + he1);


        System.out.println("\n----- PRUEBA equals() -----");

        // ===== PROBAR EQUALS =====
        System.out.println("he1.equals(he2): " + he1.equals(he2));
        System.out.println("he2.equals(he3): " + he2.equals(he3));

    }
}
