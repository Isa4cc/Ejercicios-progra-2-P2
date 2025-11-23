package udla.ibenitez.ej3;

public class Medio {
    //atributos
    protected String titulo;
    protected int anio;
    protected boolean disponibilidad;

    //Constuctores

    public Medio(String titulo, int anio, boolean disponibilidad) {
        this.titulo = titulo;
        this.anio = anio;
        this.disponibilidad = disponibilidad;
    }

    public Medio() {
    }

    //get&set

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public boolean isDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    //Metodos
    public void mostrarInformacion(){
        System.out.println("======================");
        System.out.println("Título: " + this.titulo);
        System.out.println("Año: " + this.anio);
        System.out.println("Disponibilidad: " + this.disponibilidad);
    }

    public double calcularMulta(){
        return 0.0;
    }
}
