package udla.ibenitez.ej1;

public class Vehiculo {
    /**Declaración de atributos*/
    protected String marca;
    protected String modelo;
    protected int anio;
    protected double precio;

    /**Constructores*/
    public Vehiculo() {
    }

    public Vehiculo(String marca, String modelo, int anio, double precio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
    }

    /**Getter y Setters*/
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**Métodos de programador*/
    public double calcularDepreciacion(){
        double precioDevaluado = precio;
        int aniosPasados = 2025-this.anio;
        for (int i = 0; i < aniosPasados; i++) {
            precioDevaluado = precio * .9;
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
