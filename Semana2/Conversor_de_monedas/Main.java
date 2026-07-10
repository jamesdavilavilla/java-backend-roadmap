package Semana2.Conversor_de_monedas;

import java.util.Scanner;
public class Main {
    public static void convertir(double tasa,String moneda,Scanner sc){
        System.out.println("Ingrese la cantidad a convertir: ");
        double Cantidad = sc.nextDouble();
        if (Cantidad <= 0){
            System.out.println("No se permiten cantidades menores o iguales a 0");
            return;
        }
        double resultado = Cantidad * tasa;
        System.out.printf("Tiene en total %.2f %s%n", resultado, moneda);
        System.out.println();
    }
    public static void mostrarMenu(){
        System.out.println("====================");
        System.out.println("CONVERSOR DE MONEDAS");
        System.out.println("====================");
        System.out.println("1.COP -> USD");
        System.out.println("2.COP -> EUR");
        System.out.println("3.USD -> COP");
        System.out.println("4.EUR -> COP");
        System.out.println("5.Salir");
        System.out.println("");
        System.out.println("Seleccione una opciòn;");

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            mostrarMenu();
            opcion = sc.nextInt();
            switch (opcion){
                case 1:
                    System.out.println("Conversor COP ->USD");
                    convertir(0.00030,"USD",sc);
                    break;
                case 2:
                    System.out.println("Conversor COP ->EUR");
                    convertir(0.00026,"EUR",sc);
                    break;
                case 3:
                    System.out.println("Conversor USD -> COP");
                    convertir(3357.22,"COP",sc);

                    break;
                case 4:
                    System.out.println("Conversor EUR ->COP");
                    convertir(3849.20,"COP",sc);
                    break;
                case 5:
                    break;
                default:System.out.println("Opcion invalida");

            }
        }while (opcion != 5);
        System.out.println("Saliendo...");
        System.out.println("Gracias por usar el conversor de Monedas");
        sc.close();
    }
}