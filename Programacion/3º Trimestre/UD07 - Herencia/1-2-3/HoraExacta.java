/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a01_Herencia;
/**
 *
 * @author Supre
 */
public class HoraExacta extends Hora { //HoraExacta hereda todos los métodos y atributos accesibles de Hora.

    private int segundos;

    // Constructor
    public HoraExacta(int hora, int minutos, int segundos) {
        super(hora, minutos);   // llama al constructor de la clase padre Hora, 
        //Sirve para inicializar hora y minutos.

        if (segundos >= 0 && segundos <= 59) {
            this.segundos = segundos;
        } else {
            this.segundos = 0;
        }
    }

    // Cambiar segundos
    public boolean setSegundos(int valor) {
        if (valor >= 0 && valor <= 59) {
            segundos = valor;
            return true;
        }
        return false;
    }

    // Incrementa un segundo
    @Override 
    public void inc() { //Se redefine porque ahora:
        segundos++; //primero incrementa segundos

        if (segundos == 60) { //si llega a 60:
            segundos = 0; //vuelve a 0
            super.inc(); // incrementa un minuto usando el método de la clase padre
        }
    }

    // Representación en texto
    @Override
    public String toString() { //para aprovechar la representación de Hora y añadir los segundos.
        return super.toString() + ":" + segundos;
    }
    
    @Override
public boolean equals(Object obj) {

    if (this == obj) { //Comprueba si son exactamente el mismo objeto en memoria.
        return true; //Si lo son → true.
    }

    if (obj == null || getClass() != obj.getClass()) { //Si es null → no son iguales.
        return false; //Si no es un objeto HoraExacta → no se puede comparar.
    }

    HoraExacta otra = (HoraExacta) obj; /* El parámetro llega como Object, así que hay que convertirlo
    a HoraExacta para acceder a sus datos.*/

    return this.toString().equals(otra.toString()); //Compara las dos horas exactas.
    }
}

