package udla.ibenitez.ej2;

public class EmpleadoTiempoCompleto extends Empleado{
    /**Atributos propios de subclase*/
    private double bono_anual;

    /**Constructores--Métodos get & set*/
    public EmpleadoTiempoCompleto(String nombre, int id, double salario_base) {
        super(nombre, id, salario_base);
    }

    public EmpleadoTiempoCompleto(String nombre, int id, double salario_base, double bono_anual) {
        super(nombre, id, salario_base);
        this.bono_anual = bono_anual;
    }

    public double getBono_anual() {
        return bono_anual;
    }

    public void setBono_anual(double bono_anual) {
        this.bono_anual = bono_anual;
    }

    /**Métodos de Isa4cc*/
    @Override
    public double calcularSalario(){
        return this.salario_base + (this.bono_anual/12);
    }
    public void mostrarDatos(double bono){
        double salarioConBono = calcularSalario();
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Número de identificación: " + this.id);
        System.out.println("Sueldo actualizado: " + salarioConBono);
    }
}
