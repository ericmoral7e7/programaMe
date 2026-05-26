package org.example;

import java.util.Scanner;

public class TecladoDeTelevisor {
    static void main() {
        Scanner scaner = new Scanner(System.in);

        while (scaner.hasNext()){
            int filas = scaner.nextInt();
            int columnas = scaner.nextInt();
            int numTextosIntroucir = scaner.nextInt();

            System.out.println("filas " + filas + " columnas " + columnas + " numtextosaintroducir " + numTextosIntroucir);

            char[][] matriu = new char[][][filas][columnas];

            while (filas-- > 0){
                while (columnas --> 0){
                    matriu[filas][columnas] = scaner.next().;
                }
            }

            while (filas-- > 0){
                while (columnas --> 0){
                    System.out.println(matriu[filas][columnas]);
                }
                System.out.println();
            }
        }
    }
}
