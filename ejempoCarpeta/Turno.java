import java.time.LocalDate;

public class Turno implements Imprimible{
    private LocalDate fecha;
    private Animal animal;
    public Turno(LocalDate fecha, Animal animal){
        this.fecha = fecha;
        this.animal = animal;
    }
    @Override
    public String getContenidoImpresion(){
        return "Turno del " + fecha.toString() + " para " + animal.getNombre();
    }
}
