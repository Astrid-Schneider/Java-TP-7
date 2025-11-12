/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopractico7;

/**
 *
 * @author SFC
 */
public class Vehiculo {
    
    // Atributos protegidos para que las subclases los vean
    protected String marca;
    protected String modelo;

    // Constructor
    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    // Metodo que luego sera sobrescrito por las subclases
    public void mostrarInfo() {
        System.out.println("Modelo: " + modelo + ", marca: " + marca);
    }
    
}
