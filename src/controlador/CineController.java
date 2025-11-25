package controlador;

import javafx.scene.Scene;
import javafx.stage.Stage;
import modelo.Butaca;
import modelo.Cine;
import modelo.Cliente;
import modelo.Sala;
import vista.*;

public class CineController {
    private Stage stage;
    private Cine cine;

    public CineController(Stage stage, Cine cine) {
        this.stage = stage;
        this.cine = cine;
    }
    
    
    public void mostrarLogin(){
        LoginController controller = new LoginController(cine);
        LoginView vista = new LoginView(this,controller);
        stage.setScene(new Scene(vista.getRoot(),600,400));
    }
    
    public void mostrarSalas(String emailCliente){
        SalaController controller = new SalaController(cine);
        SalaView vista = new SalaView(this,controller,emailCliente);
        stage.setScene(new Scene(vista.getRoot(),600,400));
         
    }
    public void mostrarButacas(String emailCliente,Sala sala){
        ButacaController controller = new ButacaController(cine);
        ButacasView vista = new ButacasView(this,controller,sala,emailCliente);
        stage.setScene(new Scene(vista.getRoot(),600,400));
        
    }
    
    public void mostrarConfirmacion(String emailCliente,Sala sala,Butaca butaca){
        Cliente c = cine.buscarCliente(emailCliente);
        ConfirmacionView vista = new ConfirmacionView(this,sala,butaca,c,emailCliente);
        stage.setScene(new Scene(vista.getRoot(),600,400));
        
    }
}
