package udla.ibenitez.ej3;

public class Dvd extends Medio{
    private int duracion_minutos;

    public Dvd() {
    }

    public Dvd(String titulo, int anio, boolean disponibilidad) {
        super(titulo, anio, disponibilidad);
    }

    public Dvd(String titulo, int anio, boolean disponibilidad, int duracion_minutos) {
        super(titulo, anio, disponibilidad);
        this.duracion_minutos = duracion_minutos;
    }

    public int getDuracion_minutos() {
        return duracion_minutos;
    }

    public void setDuracion_minutos(int duracion_minutos) {
        this.duracion_minutos = duracion_minutos;
    }

    //metodos
    @Override
    public double calcularMulta(){
        if (duracion_minutos>120){
            if (!isDisponibilidad()){
                return 2 * 1.0;
            }
            return 1.0;
        }else {
            if (!isDisponibilidad()){
                return 2 * 0.5;
            }
            return 0.5;
        }
    }

    @Override
    public void mostrarInformacion() {
        double multas = calcularMulta();
        super.mostrarInformacion();
        System.out.println("Multa: x" + multas);
    }
}