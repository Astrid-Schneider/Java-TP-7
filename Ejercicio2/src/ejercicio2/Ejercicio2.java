/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author SFC
 */
public class Ejercicio2 {

    public static void main(String[] args) {

        // crear un array (lista) de figuras usando polimorfismo
        List<Figura> figuras = new ArrayList<>();

        figuras.add(new Rectangulo(4.0, 4.0, "Rectangulo 1"));
        figuras.add(new Rectangulo(6.0, 4.0, "Rectangulo 2"));
        figuras.add(new Circulo(10.0, "Circulo 1"));
        figuras.add(new Circulo(15.0, "Circulo 2"));

        // recorrer y mostrar el area de cada una
        for (Figura f : figuras) {
            f.mostrarArea();
        }
    }
    }
    

