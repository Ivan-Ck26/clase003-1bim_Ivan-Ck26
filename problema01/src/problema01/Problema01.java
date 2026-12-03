/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema01;

import java.util.Locale;
import java.util.Scanner;

public class Problema01 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String cadenaReporte = "";
        String cadenaPortatiles = "";

        int contadorAlquileres = 0;
        int totalDias = 0;
        double totalRecaudado = 0.0;

        boolean continuar = true;

        while (continuar) {
            System.out.print("Ingrese el nombre del cliente: ");
            String cliente = entrada.nextLine();

            System.out.println("Seleccione el tipo de equipo:");
            System.out.println("1 - Computadora portátil ($15.00/día)");
            System.out.println("2 - Proyector ($20.00/día)");
            System.out.println("3 - Tableta ($8.00/día)");
            System.out.print("Código: ");
            int codigo = entrada.nextInt();

            System.out.print("Ingrese el número de días de alquiler: ");
            int dias = entrada.nextInt();
            entrada.nextLine(); // Limpiar salto de línea pendiente

            String nombreEquipo = "";
            double tarifaDiaria = 0.0;

            if (codigo == 1) {
                nombreEquipo = "Computadora portátil";
                tarifaDiaria = 15.00;
                cadenaPortatiles = String.format("%s%s\n", cadenaPortatiles, cliente);
            } else if (codigo == 2) {
                nombreEquipo = "Proyector";
                tarifaDiaria = 20.00;
            } else if (codigo == 3) {
                nombreEquipo = "Tableta";
                tarifaDiaria = 8.00;
            } else {
                nombreEquipo = "Equipo no válido";
                tarifaDiaria = 0.0;
            }

            double valorAlquiler = dias * tarifaDiaria;

            contadorAlquileres++;
            totalDias += dias;
            totalRecaudado += valorAlquiler;

            cadenaReporte = String.format(
                    "%s%d. %s -%s-, %d días, valor $%.2f\n",
                    cadenaReporte,
                    contadorAlquileres,
                    cliente,
                    nombreEquipo,
                    dias,
                    valorAlquiler
            );

            System.out.print("¿Desea registrar otro alquiler? (s/n): ");
            String opcion = entrada.nextLine();

            if (opcion.equalsIgnoreCase("n")) {
                continuar = false;
            }
        }

        double promedioRecaudado = 0.0;
        if (contadorAlquileres > 0) {
            promedioRecaudado = totalRecaudado / contadorAlquileres;
        }

        System.out.println("\nREPORTE DE ALQUILERES");
        System.out.print(cadenaReporte);

        System.out.println("\nLISTADO DE CLIENTES DE COMPUTADORAS PORTÁTILES");
        System.out.print(cadenaPortatiles);

        System.out.println("\nRESUMEN");
        System.out.printf("Total de alquileres realizados: %d%n", contadorAlquileres);
        System.out.printf("Total de días de alquiler: %d%n", totalDias);
        System.out.printf(Locale.US, "Total recaudado: $%.2f%n", totalRecaudado);
        System.out.printf(Locale.US, "Promedio recaudado por alquiler: $%.2f%n", promedioRecaudado);

        entrada.close();
    }
}