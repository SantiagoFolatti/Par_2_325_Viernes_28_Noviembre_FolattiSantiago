package vista;

import controlador.CineController;
import javafx.application.Application;
import javafx.stage.Stage;
import modelo.Cine;
import persistencia.PersistenciaDatos;


public class Main extends Application{
    private Cine cine;
    
    @Override
    public void start(Stage stage) {
        
        cine = PersistenciaDatos.cargar();
        CineController cineController = new CineController(stage,cine);
        cineController.mostrarLogin();
        
        stage.setTitle("CINE UTN");
        stage.show();

    }
     

    @Override
    public void stop(){
        PersistenciaDatos.guardar(cine);
    }
    

    public static void main(String[] args) {
        launch();
    }
}
