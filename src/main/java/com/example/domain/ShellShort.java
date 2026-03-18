/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.domain;

import java.util.Arrays;
import java.util.Random;

public class ShellShort {

    public static void main(String[] args) {
        // Prueba rápida con un arreglo chiquito
        int[] numeros = { 12, 34, 54, 2, 3 };
        System.out.println("Arreglo original: " + Arrays.toString(numeros));
        
        ordenarShell(numeros);
        
        System.out.println("Arreglo ordenado: " + Arrays.toString(numeros));

        // --- Prueba de rendimiento (Lo que pide el profe) ---
        System.out.println("\n--- Prueba con muchos datos ---");
        int tamano = 10000; 
        int[] datosGrandes = generarArregloRandom(tamano);
        
        long inicio = System.nanoTime();
        ordenarShell(datosGrandes);
        long fin = System.nanoTime();
        
        // Convertimos nanosegundos a milisegundos para que se lea mejor
        double tiempo = (fin - inicio) / 1_000_000.0;
        System.out.println("Tiempo para ordenar " + tamano + " datos: " + tiempo + " ms");
    }

    // Aquí está la lógica del Shell Sort
    public static void ordenarShell(int[] arr) {
        int n = arr.length;

        // Empezamos con un salto (gap) de la mitad del tamaño del arreglo
        for (int gap = n / 2; gap > 0; gap /= 2) {

            // Hacemos un Insertion Sort modificado para ese salto
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j;
                
                // Movemos los elementos del sub-arreglo que sean mayores a temp
                for (j = i; j >= gap && arr[j - gap] > temp; j -= gap) {
                    arr[j] = arr[j - gap];
                }
                
                // Ponemos el elemento guardado en su lugar
                arr[j] = temp;
            }
        }
    }

    // Función auxiliar para llenar el arreglo con números al azar
    public static int[] generarArregloRandom(int cantidad) {
        Random rand = new Random();
        int[] arreglo = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            arreglo[i] = rand.nextInt(10000); // Números entre 0 y 10000
        }
        return arreglo;
    }
}
