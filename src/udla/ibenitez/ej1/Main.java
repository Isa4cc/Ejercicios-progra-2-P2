package udla.ibenitez.ej1;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Auto> autos = new ArrayList<>();
        ArrayList<Moto> motos = new ArrayList<>();

        System.out.print("Ingrese la marca: ");
        String marca = sc.nextLine();

        System.out.print("Ingrese el modelo: ");
        String modelo = sc.nextLine();

        System.out.println("Ingrese el año de fabricación: ");
        int anio = sc.nextInt();

        System.out.print("Ingrese el precio: ");
        double precio = sc.nextDouble();

        System.out.println("Ingrese el número de puertas: ");
        int puertas = sc.nextInt();
        sc.nextLine();
        autos.add(new Auto(marca, modelo, anio, precio, puertas));


        //auto 2
        System.out.print("Ingrese la marca: ");
        marca = sc.nextLine();

        System.out.print("Ingrese el modelo: ");
        modelo = sc.nextLine();

        System.out.println("Ingrese el año de fabricación: ");
        anio = sc.nextInt();

        System.out.print("Ingrese el precio: ");
        precio = sc.nextDouble();

        System.out.println("Ingrese el número de puertas: ");
        puertas = sc.nextInt();
        sc.nextLine();
        autos.add(new Auto(marca, modelo, anio, precio, puertas));

        System.out.println("====AUTOS INGRESADOS CON ÉXITO: 2====");
        System.out.print("Ingrese la marca: ");
        marca = sc.nextLine();

        System.out.print("Ingrese el modelo: ");
        modelo = sc.nextLine();

        System.out.println("Ingrese el año de fabricación: ");
        anio = sc.nextInt();

        System.out.print("Ingrese el precio: ");
        precio = sc.nextDouble();

        System.out.println("Ingrese el cilindraje (cc): ");
        int cilindrada = sc.nextInt();
        sc.nextLine();
        motos.add(new Moto(marca, modelo, anio, precio, cilindrada));
        System.out.println("====MOTOS INGRESADAS CON ÉXITO: 2====");

        System.out.println("Info de los vehículos");
        System.out.println();
        System.out.println("=====Automóviles=====");
        for (Auto auto : autos){
            auto.mostrarInfo();
        }
        System.out.println();
        System.out.println("====Motocicletas====");
        for (Moto moto: motos){
            moto.mostrarInfo();
        }


    }
}