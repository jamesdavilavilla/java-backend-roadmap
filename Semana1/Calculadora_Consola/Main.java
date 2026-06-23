import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("==CALCULADORA JAVA==");
        System.out.println("Bienvenido a el programa\n");
        String Menu = "Selecciona una operaciòn:\n1.Sumar\n2.Restar\n3.Multiplicar\n4.Dividir";
        System.out.println(Menu);
        int opcion = sc.nextInt();
        System.out.println("==Ingrese el primer numero==");
        double numero_1 = sc.nextDouble();
        System.out.println("==Ingrese el segundo numero==");
        double numero_2 = sc.nextDouble();
        sc.close();
        if (opcion == 4 && numero_2 == 0){
            System.out.println("No se puede dividir entre 0");
            return;
        }
        switch (opcion){
            case 1:
                System.out.println("===================");
                System.out.println("Resultado: "+ (numero_1 + numero_2));
                System.out.println("Operacion completada correctamente");
                System.out.println("===================");
                break;
            case 2:
                System.out.println("===================");
                System.out.println("Resultado: "+(numero_1-numero_2));
                System.out.println("Operacion completada correctamente");
                System.out.println("===================");
                break;
            case 3:
                System.out.println("===================");
                System.out.println("Resultado: "+ (numero_1 * numero_2));
                System.out.println("Operacion completada correctamente");
                System.out.println("===================");
                break;
            case 4:
                System.out.println("===================");
                System.out.println("Resultado: "+ (numero_1 / numero_2));
                System.out.println("Operacion completada correctamente");
                System.out.println("===================");
                break;
            default:
                System.out.println("==Opcion invalida intenta de nuevo==");
        }




    }
}