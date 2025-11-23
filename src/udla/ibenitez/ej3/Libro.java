package udla.ibenitez.ej3;

public class Libro extends Medio{
    private int numero_paginas;

    //constructores-get&set

    public Libro() {
    }

    public Libro(String titulo, int anio, boolean disponibilidad) {
        super(titulo, anio, disponibilidad);
    }

    public Libro(String titulo, int anio, boolean disponibilidad, int numero_paginas) {
        super(titulo, anio, disponibilidad);
        this.numero_paginas = numero_paginas;
    }

    public int getNumero_paginas() {
        return numero_paginas;
    }

    public void setNumero_paginas(int numero_paginas) {
        this.numero_paginas = numero_paginas;
    }
    //metodos
    @Override
    public double calcularMulta(){
        if (isDisponibilidad()){
            return 0.5 * ((double) this.numero_paginas /100);
        }
        return 2.0;
    }

    @Override
    public void mostrarInformacion() {
        double multas = calcularMulta();
        super.mostrarInformacion();
        System.out.println("Multa: x" + multas);
    }
}
