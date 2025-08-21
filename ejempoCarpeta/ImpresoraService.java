import java.time.LocalDate;

public class ImpresoraService {
    public void imprimirDocumento(Imprimible doc){
        if( doc != null) {
            String contenido = doc.getContenidoImpresion();
            System.out.println("--- INICIO DOCUMENTO ---");
            System.out.println(contenido);
            System.out.println("--- FIN DOCUMENTO ---");
        }
    }
    public void gestionarImpresion(){
        Animal a = new Perro("Bobby");
        Turno t = new Turno(LocalDate.now(), a);
        imprimirDocumento(t);
    }
}


