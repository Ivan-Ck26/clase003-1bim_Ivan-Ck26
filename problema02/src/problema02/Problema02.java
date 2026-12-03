/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema02;

import java.util.Locale;

public class Problema02 {

    public static void main(String[] args) {
        int numerador = 2;
        int denominador = 5;
        String cadenaExpresion = "";
        double sumaTotal = 0.0;

        while (numerador <= 9) {
            double termino = (double) numerador / denominador;
            sumaTotal += termino;

            if (numerador < 9) {
                cadenaExpresion = String.format("%s%d/%d + ", cadenaExpresion, numerador, denominador);
            } else {
                cadenaExpresion = String.format("%s%d/%d", cadenaExpresion, numerador, denominador);
            }

            numerador++;
            denominador += 3;
        }

        System.out.println("Expresión matemática:");
        System.out.println(cadenaExpresion);
        System.out.printf(Locale.US, "Resultado numérico: %.4f%n", sumaTotal);
    }
}
