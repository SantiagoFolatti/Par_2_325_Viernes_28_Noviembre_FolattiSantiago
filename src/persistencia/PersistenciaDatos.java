package persistencia;


import java.io.*;
import modelo.Cine;


public class PersistenciaDatos {
    
    private static final String ARCHIVO = "cine.ser";
    
    public static void guardar(Cine cine) {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))){
            oos.writeObject(cine);
            
        } catch (FileNotFoundException fnfe) {
            System.out.println("Error al guardar el archivo" + fnfe.getMessage());
            
        } catch (IOException ioe) {
            System.out.println("Problemas con el archivo " + ioe.getMessage());
        }
 
    }
    
    public static Cine cargar(){
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO))){
            return (Cine)ois.readObject();
       
        } catch (IOException |ClassNotFoundException e) {
            System.out.println("Error al cargar los datos " + e.getMessage());
            return new Cine();
        }
        

    }
  
}
