package com.rh.p1_demo.logic

import kotlin.math.sqrt                 // Herramienta para calcular raíces cuadradas

object PrimeCalculator{
    fun findNthPrime(n: Int): Long{     //Fn. recibe un entero y debuelve un num grande
        if(n < 1) return 0
        var count = 0
        var number: Long = 1            // Inicio en 1, dato tipo Long para evitar overflow
                                        // Mientras no haya encontrado el número de primos deseados
        while(count < n){
            number++                    // Suma 1 al número actual
            if(isPrime(number)){
                count++
            }
        }
        return number                   // Devuelve el num prim encontrado
        }
    }
    private fun isPrime(num: Long): Boolean {
        if (num < 2) return false       // Menor a 2 no son primos

        // Revisamos desde el 2 hasta la raíz cuadrada del número elegido
        // sqrt(num.toDouble()) convierte el número a decimal para sacar la raíz
        // .toLong() convierte el resultado de vuelta a entero grande

        for (i in 2..sqrt(num.toDouble()).toLong()) { //.toLong quita los decimales
            //println(i)
            if (num % i == 0L) return false // Si el resto de la división es 0, no es primo
        }
        return true                     // Si no se puede dividir es primo
}
