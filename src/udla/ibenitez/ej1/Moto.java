package udla.ibenitez.ej1;

public class Moto extends Vehiculo{
    /**Declaración de atributos*/
    private int cilindrada;
    /**Constructores--Métodos get & set*/
    public Moto(String marca, String modelo, int anio, double precio) {
        super(marca, modelo, anio, precio);
    }

    public Moto(String marca, String modelo, int anio, double precio, int cilindrada) {
        super(marca, modelo, anio, precio);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }
    /**Métodos de Isa4cc*/
    @Override
    public double calcularDepreciacion(){
        double precioDevaluado = precio;
        int aniosPasados = 2025-this.anio;
        for (int i = 0; i < aniosPasados; i++) {
            precioDevaluado = precio * .92;
        }
        return precioDevaluado;
    }
    public void mostrarInfo(){
        System.out.println("Marca del Vehículo: " + this.marca);
        System.out.println("Modelo del Vehículo: " + this.modelo);
        System.out.println("Año de Salida: " + this.anio);
        System.out.println("Precio inicial: " + this.precio);
        double devaluado = calcularDepreciacion();
        System.out.println("Precio devaluado: " + devaluado);
    }
}
