package controlador;

import modelo.Cine;
import modelo.Cliente;


public class LoginController {
    private Cine cine;

    public LoginController(Cine cine) {
        this.cine = cine;
    }
    
    
    public Cliente login(String email, String contra,String nombre){
        Cliente c = cine.buscarCliente(email,contra,nombre);
        return c;
        
    }
    public boolean registrar(String nombre, String email,String contra){
        return cine.registrarCliente(new Cliente(nombre,email,contra));
        
    }
    

    
}
