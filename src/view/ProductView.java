package view;

import java.util.Scanner;

public class ProductView {
    Scanner sc= new Scanner(System.in);
    public int menu(){
        int op;
        do{
            System.out.println("**************************");
            System.out.println("**  elija una opción    **");
            System.out.println("**************************");
            System.out.println("*  1) ver productos     **");
            System.out.println("*  2) crear producto    **");
            System.out.println("*  3) buscar producto   **");
            System.out.println("*  4) editar producto   **");
            System.out.println("*  5) eliminar producto **");
            System.out.println("*  6) salir             **");
            System.out.println("**************************");
            System.out.println();
            op=sc.nextInt();
            sc.nextLine(); //para limpiar el buffer
            if (op>6){
                System.out.println("opción incorrecta elija otra opción");
            }
        }while(op>6);
        return op;
    }


    public double ImputPrice(){
        double price;
        while (true) {
            System.out.print("Ingrese precio del producto : ");
            if (sc.hasNextDouble()) {
                price= sc.nextDouble();
                sc.nextLine();
                break; // rompe el ciclo
            } else {
                System.out.println("solo se permiten numeros.");
                sc.next(); //  Limpia buffer
            }
        }
        return price;
    }

    public String imputName(){
        System.out.println(" Ingrese nombre del producto : ");
        return sc.nextLine();
    }

    public void showMessage(String message){

        System.out.println(message);
    }

    public void pause(){
        System.out.println();
        System.out.println("pulse enter para ver menu");
        sc.nextLine();
        for (int i = 0; i < 30; i++) {
            System.out.println();
        }
    }
}
