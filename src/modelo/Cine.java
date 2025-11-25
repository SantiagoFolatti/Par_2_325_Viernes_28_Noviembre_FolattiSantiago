package modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Cine implements Serializable{
    private List<Sala> salas = new ArrayList<>();
    private List<Entrada> entradas = new ArrayList<>();
    private List<Cliente> clientes = new ArrayList<>();

    public Cine() {
        salas.add(new Sala(1,"Zootopia 2",4,5,10000));
        salas.add(new Sala(2,"Cars 3",3,6,15000));
        salas.add(new Sala(3,"Toy Story 5",5,6,11000));

    }

    public List<Sala> getSalas() {
        return salas;
    }

    public List<Entrada> getEntradas() {
        return entradas;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    
    public Cliente buscarCliente(String email) {
        for (Cliente c : clientes){
            if(c.getEmail().equals(email)){
                return c;
            }
        }
        return null;    
    }        
    
    
    public Cliente buscarCliente(String email, String contra,String nombre){
        for (Cliente c : clientes){
            if(c.getNombre().equals(nombre) && c.getEmail().equals(email) && c.getContraseña().equals(contra)){
                return c;
            }     
        }
        return null;
    }    
    
    public Boolean registrarCliente(Cliente cliente){
        if(buscarCliente(cliente.getEmail()) != null){
            return false;
        }

        clientes.add(cliente);
        return true;
    }    

    public void venderEntrada(Cliente cliente,Sala sala,Butaca butaca){
        if(!butaca.isOcupado()){
            butaca.ocupar();
            entradas.add(new Entrada(cliente,sala,butaca));
        }
        
    }


}
