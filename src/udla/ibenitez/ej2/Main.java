package udla.ibenitez.ej2;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Empleado> empleados = new ArrayList<>();

        String nombre;
        int id;
        double salario;

        System.out.println("=====Sistema Nomina Empleados=====");
        System.out.println();

        for (int i = 0; i < 2; i++) {
            System.out.print("Ingrese el nombre del empleado: ");
            nombre = sc.nextLine();
            System.out.print("Ingrese el numero de identificación del usuario: ");
            id = sc.nextInt();
            System.out.print("Ingrese el salario: ");
            salario = sc.nextDouble();
            boolean tipo;//Por defecto, true
            sc.nextLine();
            System.out.println("Su empleado es de tiempo completo? Escriba true/false:");
            tipo = sc.nextBoolean();
            if (tipo){
                System.out.println("Ingrese el bono anual que recibe:");
                double bono = sc.nextDouble();

                System.out.println("Empleado " + i + " registrado con éxito.");
                System.out.println();
                empleados.add(new EmpleadoTiempoCompleto(nombre, id, salario, bono));
                sc.nextLine();
            } else {
                System.out.println("Ingrese la cantidad de horas trabajadas:");
                int horas = sc.nextInt();
                System.out.println("Empleado " + i + " registrado con éxito.");
                System.out.println();
                empleados.add(new EmpleadoMedioTiempo(nombre, id, salario, horas));
                sc.nextLine();
            }
            System.out.println("====================");
        }

        System.out.println("====Información de cada empleado====");
        System.out.println("Empleados tiempo completo:");
        for (Empleado empleado: empleados){
            if (empleado instanceof EmpleadoTiempoCompleto empTC) {
                empTC.mostrarDatos();
                System.out.println("Salario con bono: $" + empTC.calcularSalario());
                System.out.println("--------------------");
            }
        }

        System.out.println("\nEmpleados medio tiempo:");
        for (Empleado empleado: empleados){
            if (empleado instanceof EmpleadoMedioTiempo empMT) {
                empMT.mostrarDatos();
                System.out.println("Salario por horas: $" + empMT.calcularSalario());
                System.out.println("--------------------");
            }
        }
// Después de mostrar la información de cada empleado
        System.out.println("\n====Cálculo de Nómina Total====");
        double nominaTotal = 0;

        for (Empleado empleado : empleados) {
            nominaTotal += empleado.calcularSalario();
        }

        System.out.println("Nómina total a pagar: $" + nominaTotal);

    }
}