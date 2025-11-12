/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopractico7;

/**
 *
 * @author SFC
 */
public class Auto extends Vehiculo {
    
    // Atributo extra de Auto
    private int cantidadDePuertas;

    // Constructor: recibe puertas, marca y modelo. Llama a super para setear marca y modelo.
    public Auto(int cantidadDePuertas, String marca, String modelo) {
        super(marca, modelo);
        this.cantidadDePuertas = cantidadDePuertas;
    }

    // Sobrescritura del metodo para agregar la info especifica del auto
    @Override
    public void mostrarInfo() {
        System.out.println("Modelo: " + this.modelo + ", marca: " + this.marca
                + ", cantidad de puertas: " + this.cantidadDePuertas);
    }
}
