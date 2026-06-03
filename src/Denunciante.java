

import java.util.ArrayList;

public class Denunciante {
	private String nombre;
	private String apellido;
	private String DNI;
	private String mail;
	private int puntosAcumulados;
	private ArrayList <RegistroCanje> RegistroCanjes;
	private ArrayList <Denuncia> RegistroDenuncias;
	
	
	public Denunciante(String nombre, String apellido, String DNI, String mail, int puntosAcumulados, ) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.DNI = DNI;
		this.mail = mail;
		this.puntosAcumulados = puntosAcumulados;
		this.RegistroCanjes = new ArrayList<>();
        this.RegistroDenuncias = new ArrayList<>();
		
	}
	
	
	public void setPuntos(int puntos){
		this.puntosAcumulados = puntos;
	}
	
	public int getPuntos() {
		return puntosAcumulados;
	}
	
	public void agregarDenuncia(Denuncia d) {
		RegistroDenuncias.add(d);
	}
	
	public void canjearRecompensa(CatalogoRecompensa r) {
	    if (puntosAcumulados >= r.getPuntosRequeridos()) {
	        puntosAcumulados -= r.getPuntosRequeridos();
	        RegistroCanjes.add(new RegistroCanje(r));
	    } else {
	        System.out.println("Puntos insuficientes para canjear: " + r.getNombreRecompensa());
	    }
	}
	
	 public ArrayList<Denuncia> getDenuncias() {
	        return RegistroDenuncias;
	    }
	
	public void sumarPuntos(int pts) {
		puntosAcumulados += pts;
		
	}
	

}
