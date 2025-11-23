package udla.ibenitez.ej3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        List<Libro> libroList = new ArrayList<>();
        List<Dvd> dvdList = new ArrayList<>();

        libroList.add(new Libro("La Biblia", 1, true, 1500));
        libroList.add(new Libro("Don Quijote de la Mancha", 1520, true, 1000));
        libroList.add(new Libro("Homo Deus", 2016, false, 320));

        dvdList.add(new Dvd("Avengers Endgame", 2019, false, 240));
        dvdList.add(new Dvd("Tren a Busán", 2020, true, 100));
        dvdList.add(new Dvd("Inception", 2010, true, 130));

        System.out.println("====SISTEMA DE GESTIÓN DE BIBLIOTECA MULTIMEDIOS====");
        System.out.println();
        System.out.println("===Libros===");
        for (Libro libros : libroList){
            libros.mostrarInformacion();
        }
        System.out.println("==================");
        System.out.println("===DVD===");
        for (Dvd dvds: dvdList){
            dvds.mostrarInformacion();
        }

        //total multas
        double sumamultasdvd = 0, multalibros = 0, multadvd = 0, sumamultaslibro=0;
        for (Libro libros: libroList){
            multalibros = libros.calcularMulta();
            sumamultaslibro += multalibros;
        }
        for (Dvd dvds : dvdList){
            multadvd = dvds.calcularMulta();
            sumamultasdvd += multadvd;
        }
        double total=sumamultasdvd+sumamultaslibro;
        System.out.println("====Multas====");
        System.out.println("Multas por DVDs: " + sumamultasdvd);
        System.out.println("Multas por libros: " + sumamultaslibro);
        System.out.println("Suma Total: " + total);
    }
}