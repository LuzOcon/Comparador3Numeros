package comparacion.numeros;
import java.util.Scanner;

public class ComparacionNumeros {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);
        System.out.println("Ingrese un numero");
        int a = userInput.nextInt();
        System.out.println("Ingrese un segundo numero");
        int b = userInput.nextInt();
        System.out.println("Ingrese un tercer numero");
        int c = userInput.nextInt();

        int mayor = 0;
        int centro = 0;
        int menor = 0;


       if (a >= b && a >=c){
           mayor = a;
           if (b >= c){
               centro = b;
               menor = c;
           }
           else {
               centro = c;
               menor = b;
           }
       }
       else if (b >= a && b >= c) {
           mayor = b;
           if (a >= c){
               centro = a;
               menor = c;
           }
           else{
               centro = c;
               menor = a;
           }
       }
       else if (c >= a && c >= b){
           mayor = c;
           if (a >= b){
               centro = a;
               menor = b;
           }
           else {
               centro = b;
               menor = a;
           }
       }

        System.out.println(mayor + " " + centro + " " + menor);
        System.out.println(menor + " " + centro + " " + mayor);

        if (mayor == centro && centro == menor){
            System.out.println("Los tres numeros son iguales");
        } else if (mayor == centro || centro == menor) {
            System.out.println("Dos numeros son iguales");
        } else
            System.out.println(":)");
    }
}
