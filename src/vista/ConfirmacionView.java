package vista;

import controlador.CineController;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import modelo.Butaca;
import modelo.Cliente;
import modelo.Sala;


public class ConfirmacionView {
    private VBox root;

    public ConfirmacionView(CineController cineController, Sala sala,Butaca butaca,Cliente cliente,String emailCliente) {
        root = new VBox(20);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");
        
        Label titulo = new Label("DETALLES DE LA COMPRA");
        titulo.setStyle("-fx-font-size: 20; -fx-font-weight: bold;");
        
        
        Label lblusuario = new Label("Usuario : " + cliente.getNombre());
        Label lblemail = new Label("Email : " + emailCliente);
        Label lblsala = new Label("Numero de sala : " + sala.getNumero());
        Label lblpelicula = new Label("Pelicula : " + sala.getPelicula());
        Label lblbutaca = new Label("Butaca : " + " F" + butaca.getFila() + ":" + " N" + butaca.getNumero());
        Label lblprecio = new Label("Precio : " + "$" +sala.getPrecio());
        
        
        Button btnVolver = new Button("Volver");
        Button btnSalir = new Button("Cerrar Sesion");
        
        btnVolver.setOnAction(eh -> {cineController.mostrarSalas(emailCliente);});
        btnSalir.setOnAction(eh -> {cineController.mostrarLogin();});
        
        
        root.getChildren().addAll(titulo,lblusuario,lblemail,lblsala,lblpelicula,lblbutaca,lblprecio,btnVolver,btnSalir);
    }

    public VBox getRoot() {
        return root;
    }
    
    

}