package modelo;

import java.io.Serializable;


public class Sala implements Serializable{
    private int numero;
    private String pelicula;
    private double precio;
    private Butaca[][] butacas;

    public Sala(int numero, String pelicula, int filas , int columnas, double precio) {
        this.numero = numero;
        this.pelicula = pelicula;
        this.precio = precio;
        this.butacas = new Butaca[filas][columnas];
        
        
        //Rango de las salas
        for(int i = 0; i < filas; i++){
            for(int j = 0; j < columnas; j++){
                butacas[i][j] = new Butaca(i+1 , j+1);
            }
        }
        
    }

    public int getNumero() {
        return numero;
    }

    public String getPelicula() {
        return pelicula;
    }
    
    public double getPrecio() {
        return precio;
    }
    
    public Butaca[][] getButaca() {
        return butacas;
    }

}
