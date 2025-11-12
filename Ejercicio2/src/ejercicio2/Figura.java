/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author SFC
 */
public abstract class Figura {

    // atributo comun
    protected String nombre;

    // constructor
    public Figura(String nombre) {
        this.nombre = nombre;
    }

    // contrato: cada figura calcula su area
    public abstract double calcularArea();

    // para imprimir
    public void mostrarArea() {
        System.out.println("Area de " + nombre + " = " + calcularArea());
    }
}
