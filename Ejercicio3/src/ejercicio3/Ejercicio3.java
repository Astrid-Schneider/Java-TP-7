/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio3;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author SFC
 */
public class Ejercicio3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         List<Empleado> empleados = new ArrayList<>();

        empleados.add(new EmpleadoPlanta("Ana"));
        empleados.add(new EmpleadoPlanta("Bruno"));
        empleados.add(new EmpleadoTemporal("Carla"));
        empleados.add(new EmpleadoTemporal("Diego"));

        int cantPlanta = 0;
        int cantTemporal = 0;

        System.out.println("=== Sueldos ===");
        for (Empleado e : empleados) {
            double sueldo = e.calcularSueldo(); // polimorfismo

            // clasificacion con instanceof (pedido por la consigna)
            String tipo;
            if (e instanceof EmpleadoPlanta) {
                tipo = "Planta";
                cantPlanta++;
            } else if (e instanceof EmpleadoTemporal) {
                tipo = "Temporal";
                cantTemporal++;
            } else {
                tipo = "Desconocido";
            }

            System.out.println(e.getNombre() + " (" + tipo + ") cobra: " + sueldo);
        }

        System.out.println("\n=== Resumen ===");
        System.out.println("Total planta: " + cantPlanta);
        System.out.println("Total temporal: " + cantTemporal);
    }
    }
    

