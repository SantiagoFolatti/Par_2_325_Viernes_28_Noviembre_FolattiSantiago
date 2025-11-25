package controlador;

import java.util.List;
import modelo.Cine;
import modelo.Sala;


public class SalaController {
    private Cine cine;

    public SalaController(Cine cine) {
        this.cine = cine;
    }
    
    public List<Sala> obtenerSalas(){
        return cine.getSalas();
    }
    
    public boolean validarSeleccion(Sala sala){
        return sala != null;

    }
    
    
    
}
