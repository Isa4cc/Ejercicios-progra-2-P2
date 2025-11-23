package udla.ibenitez.ej1;

public class Auto extends Vehiculo{
    /**Declaración de atributos*/
    private int numero_puertas;
    /**Constructores y Métodos get & set*/
    public Auto(String marca, String modelo, int anio, double precio) {
        super(marca, modelo, anio, precio);
    }

    public Auto(String marca, String modelo, int anio, double precio, int numero_puertas) {
        super(marca, modelo, anio, precio);
        this.numero_puertas = numero_puertas;
    }

    public int getNumero_puertas() {
        return numero_puertas;
    }

    public void setNumero_puertas(int numero_puertas) {
        this.numero_puertas = numero_puertas;
    }

    /**Métodos de Isa4cc*/
    @Override
    public double calcularDepreciacion(){
        double precioDevaluado = precio;
        int aniosPasados = 2025-this.anio;
        for (int i = 0; i < aniosPasados; i++) {
            precioDevaluado = precio * .85;
        }
        return precioDevaluado;
    }
    public void mostrarInfo(){
        System.out.println("Marca del Vehículo: " + this.marca);
        System.out.println("Modelo del Vehículo " + this.modelo);
        System.out.println("Número de puertas del Vehículo: " + this.numero_puertas);
        System.out.println("Año de Salida: " + this.anio);
        System.out.println("Precio inicial: " + this.precio);
        double devaluado = calcularDepreciacion();
        System.out.println("Precio devaluado: " + devaluado);
    }
}
