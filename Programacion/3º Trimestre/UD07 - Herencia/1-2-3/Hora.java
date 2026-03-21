/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a01_Herencia;
/**
 *
 * @author Supre
 */
public class Hora {

    //Guardan la hora (0-23) y los minutos (0-59)
    private int hora;
    private int minutos;

    // Constructor
    public Hora(int hora, int minutos) { //Crea el objeto con los valores iniciales
        if (hora >= 0 && hora <= 23) {
            this.hora = hora;
        } else {
            this.hora = 0;
        }

        if (minutos >= 0 && minutos <= 59) {
            this.minutos = minutos;
        } else {
            this.minutos = 0;
        }
    }

    // Incrementa un minuto
    public void inc() {
        minutos++; //Suma 1 minuto.

        if (minutos == 60) { //Suma 1 minuto.
            minutos = 0; //vuelve a 0 suma 1 hora.
            hora++; //suma 1 hora.

            if (hora == 24) { //Si llega a 24 horas
                hora = 0; //vuelve a 0.
            }
        }
    }

    // Cambiar minutos
    public boolean setMinutos(int valor) {
        if (valor >= 0 && valor <= 59) {
            minutos = valor;
            return true; //true  -> si el valor es válido
        }
        return false; //false -> si no se puede cambiar
    }

    // Cambiar hora
    public boolean setHora(int valor) {
        if (valor >= 0 && valor <= 23) {
            hora = valor;
            return true;
        }
        return false;
    }

    // Representación en String , Se sobrescribe porque todas las clases heredan de Object 
    @Override
    public String toString() { //y este método sirve para mostrar el objeto como texto
        return hora + ":" + minutos; 
    }
}
