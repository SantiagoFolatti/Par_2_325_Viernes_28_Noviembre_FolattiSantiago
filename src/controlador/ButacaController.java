package controlador;

import modelo.Butaca;
import modelo.Cine;
import modelo.Cliente;
import modelo.Sala;


public class ButacaController {
    private Cine cine;

    public ButacaController(Cine cine) {
        this.cine = cine;
    }
    
    public Butaca[][] obtenerButacas(Sala sala){
        return sala.getButaca();

    }
    
    public boolean comprar(String email,Sala sala,Butaca butaca){
        Cliente cliente = cine.buscarCliente(email);
        if(butaca.isOcupado()){
            return false;
        }
        cine.venderEntrada(cliente, sala, butaca);
        return true;
        
    }
    
    public String obtenerSala(Sala sala){
        return sala.getPelicula();
    }
}
