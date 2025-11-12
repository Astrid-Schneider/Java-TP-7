/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio4;

/**
 *
 * @author SFC
 */
public class Animal {
        protected String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    // metodo que las subclases sobrescriben
    public void hacerSonido() {
        System.out.println("sonido generico...");
    }

    // descripcion comun
    public void describirAnimal() {
        System.out.println(getClass().getSimpleName() + " llamado " + nombre);
    }

    public String getNombre() { return nombre; }
    
}
