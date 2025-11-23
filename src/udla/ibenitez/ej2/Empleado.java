package udla.ibenitez.ej2;

public class Empleado {
    /**Declaración de atributos*/
    protected String nombre;
    protected int id;
    protected double salario_base;

    /**Constructores--Métodos get & set*/
    public Empleado(String nombre, int id, double salario_base) {
        this.nombre = nombre;
        this.id = id;
        this.salario_base = salario_base;
    }
    public Empleado() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSalario_base() {
        return salario_base;
    }

    public void setSalario_base(double salario_base) {
        this.salario_base = salario_base;
    }

    /**Métodos de Isa4cc*/
    public double calcularSalario(){
        return this.salario_base;
    }
    public void mostrarDatos(){
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Número de identificación: " + this.id);
    }
}
