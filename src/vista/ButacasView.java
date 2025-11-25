package vista;

import controlador.ButacaController;
import controlador.CineController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import modelo.Butaca;
import modelo.Sala;


public class ButacasView {
    private VBox root;
    private Butaca butacaSeleccionada = null;

    public ButacasView(CineController cineController,ButacaController controller,Sala sala,String emailCliente) {
        root = new VBox(20);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");
        
        Label titulo = new Label("Seleccion de Butacas " + sala.getPelicula());
        Label lblmsg = new Label();
        
        GridPane gp= new GridPane();
        gp.setAlignment(Pos.CENTER); // centra los botones
        gp.setHgap(10); //Espacio horizontal 
        gp.setVgap(10); //Espacio vertival 
        gp.setPadding(new Insets(10));

        
        Butaca[][] butacas = controller.obtenerButacas(sala);
        
        for(int i = 0; i < butacas.length; i++){
            for(int j = 0;j < butacas[i].length; j++){
                Butaca b = butacas[i][j];
                Button btnButacas= new Button(b.getFila() + "-" + b.getNumero());
                btnButacas.setPrefSize(60, 40);
                
                if (b.isOcupado()){
                    btnButacas.setStyle("-fx-background-color: #ff4d4d; -fx-text-fill: white;");
                    btnButacas.setDisable(true);
                } else{
                    btnButacas.setStyle("-fx-background-color: #90ee90;");
                }
                
                btnButacas.setOnAction(eh -> {
                    butacaSeleccionada = b;
                    lblmsg.setText("Seleccionaste la butaca " + b.getFila() + " N " + b.getNumero());
                });
                gp.add(btnButacas, j, i);
            }
            
        }  
        
        Button btnConfirmar = new Button("Confirmar compra");
        Button btnVolver = new Button("Volver");
              
        btnConfirmar.setOnAction(eh -> {
            if(butacaSeleccionada == null){
                lblmsg.setText("Primero seleccione la butaca"); 
                return;
            }
                
            boolean ok = controller.comprar(emailCliente, sala, butacaSeleccionada);
                   
            if(ok){
                cineController.mostrarConfirmacion(emailCliente, sala, butacaSeleccionada);
            }else{
                lblmsg.setText("Butaca ocupada"); 
            }
            });
            
        btnVolver.setOnAction(eh -> {cineController.mostrarSalas(emailCliente);});

        root.getChildren().addAll(titulo,gp,btnConfirmar,btnVolver,lblmsg);
    }
    

    public VBox getRoot() {
        return root;
    }
    

}
