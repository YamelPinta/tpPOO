
public class Representante extends Denunciante {
    private ONG nombreONG;
    private String razonSocial;

    public Representante(String nombre, String apellido, String DNI, String mail, int puntosAcumulados, ONG nombreONG, String razonSocial) {
        super(nombre, apellido, DNI, mail, puntosAcumulados);
        this.nombreONG = nombreONG;
        this.razonSocial = razonSocial;
    }
}
