/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a04y05_Herencia;
import java.util.ArrayList;
/**
 *
 * @author Supre
 */
public abstract class Instrumento {

    protected ArrayList<Nota> melodia;

    // Constructor
    public Instrumento() {
        melodia = new ArrayList<>();
    }

    // Añadir nota
    public void add(Nota n) {
        melodia.add(n);
    }

    // Método abstracto
    public abstract void interpretar();
}
