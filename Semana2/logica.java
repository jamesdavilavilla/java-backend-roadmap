public class logica {
    public static int mayor(int numero1,int numero2){
        if (numero1 > numero2){
            System.out.println("el primer numero es el mayor");
            return numero1;
        }else {
            System.out.println("el segundo numero es el mayor");
            return numero2;
        }
    }
    public static void main(String[] args){
        int mayor = mayor(2,5);
        System.out.println(mayor);
    }
}