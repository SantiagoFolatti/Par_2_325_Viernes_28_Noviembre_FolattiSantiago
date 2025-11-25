package modelo;

import java.io.Serializable;


public class Butaca implements Serializable{
    private int fila;
    private int numero;
    private boolean ocupado;

    public Butaca(int fila, int numero) {
        this.fila = fila;
        this.numero = numero;
        this.ocupado = false;
    }
    
    public int getNumero() {
        return numero;
    }

    public int getFila() {
        return fila;
    }

    public boolean isOcupado() {
        return ocupado;
    }
    
    public void ocupar(){
        this.ocupado = true;
    }
    
     
}
