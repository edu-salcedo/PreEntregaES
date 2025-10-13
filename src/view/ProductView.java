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
            op=numberValidation("Ingrese una opción : ");

            if (op>6){
                System.out.println("opción incorrecta elija otra opción");
            }

        }while(op>6);
        return op;


    }


    public double InputPrice(){
        double price;
        price= numberValidation("Ingrece precio de producto : ");
        return price;
    }

    public String inputName(){
        System.out.print("Ingrese nombre del producto : ");
        return sc.nextLine().trim();
    }
    public int inputId(){
        int id;
        id=numberValidation("Ingrese id del producto : ");
        return id;
    }

    public void showMessage(String message){

        System.out.print(message);
    }

    public void showFormat(){
        System.out.println("\n----------------------------------------");
        System.out.printf("%-5s %-25s %-10s%n", "ID", "Nombre", "Precio");
        System.out.println("----------------------------------------");
    }

    public void pause(){
        System.out.println();
        System.out.println("pulse enter para ver menu");
        sc.nextLine();
        for (int i = 0; i < 30; i++) {
            System.out.println();
        }
    }

    public int numberValidation(String message){
        int number;
        while (true) {
            System.out.print(message);
            if (sc.hasNextInt()) {
                number = sc.nextInt();
                sc.nextLine();
                if(number>0){
                    break; // rompe el ciclo
                }
                else {
                    System.out.println("el numero debe ser mayor a cero");
                }
            } else {
                System.out.println("solo se permiten numeros...");
                sc.nextLine(); //  Limpia buffer
            }
        }
        return number;
    }

    public String inputConfirmation(){

        System.out.print(" \n \n para confirmar Ingrese Y : ");
        return sc.nextLine();
    }
}
