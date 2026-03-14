package classwork;

import java.util.Scanner;

public class Classwork {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombre;
        double n1, n2, n3;
        System.out.println("Ingresa el nombre");
        nombre = sc.nextLine();
        System.out.println("Ingrese nota 1");
        n1 = sc.nextDouble();
        System.out.println("Ingrese nota 2");
        n2 = sc.nextDouble();
        System.out.println("Ingresa nota 3");
        n3 = sc.nextDouble();
        mostrarNombre(nombre);
        mostrarNotas(n1, n2, n3);
        double p = promedio(n1, n2, n3);
        System.out.println("promedio" + p);
        estado(p);
    }

    public static void mostrarNombre(String nombre) {
        System.out.println("estudiante :" + nombre);

    }

    static void mostrarNotas(double n1, double n2, double n3) {

        System.out.println("nOTa1:" + n1);
        System.out.println("nota2 " + n2);
        System.out.println("nota3 " + n3);

    }

    static double promedio(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;

    }

    static void estado(double p) {

        if (p >= 7) {
            System.out.println("aprobado");
        } else {
            System.out.println("reprobado");

        }
    }
}
