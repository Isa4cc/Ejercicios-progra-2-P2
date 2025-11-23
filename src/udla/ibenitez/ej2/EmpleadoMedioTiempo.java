package udla.ibenitez.ej2;

public class EmpleadoMedioTiempo extends Empleado{
    /**Atributos de subclase*/
    private int horas_trabajadas;


    /**Constructores--Métodos get & set*/
    public EmpleadoMedioTiempo() {
    }
    public EmpleadoMedioTiempo(String nombre, int id, double salario_base) {
        super(nombre, id, salario_base);
    }

    public EmpleadoMedioTiempo(String nombre, int id, double salario_base, int horas_trabajadas) {
        super(nombre, id, salario_base);
        this.horas_trabajadas = horas_trabajadas;
    }

    public int getHoras_trabajadas() {
        return horas_trabajadas;
    }

    public void setHoras_trabajadas(int horas_trabajadas) {
        this.horas_trabajadas = horas_trabajadas;
    }

    /**Métodos de Isa4cc*/
    @Override
    public double calcularSalario(){
        return (this.salario_base/160) * this.horas_trabajadas;
    }
    public void mostrarDatos(){
        double salarioConHoras = calcularSalario();
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Número de identificación: " + this.id);
        System.out.println("Salario: " + salarioConHoras);
    }
}
