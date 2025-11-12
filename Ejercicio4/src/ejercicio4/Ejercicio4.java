/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio4;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author SFC
 */
public class Ejercicio4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        List<Animal> animales = new ArrayList<>();
        animales.add(new Perro("Toby"));
        animales.add(new Gato("Luna"));
        animales.add(new Vaca("Blanca"));
        animales.add(new Perro("Milo"));

        System.out.println("=== Lista de animales ===");
        for (Animal a : animales) {
            a.describirAnimal();   // metodo comun
            a.hacerSonido();       // polimorfismo: se llama la version segun el tipo real
            System.out.println("---");
        }
    }
    
}
