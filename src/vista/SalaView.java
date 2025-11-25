package vista;
 
import controlador.CineController;
import controlador.SalaController;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;
import modelo.Sala;


public class SalaView {
    private VBox root;

    public SalaView(CineController cineController,SalaController controller,String EmailCliente) {
        root = new VBox(20);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");
        
        Label titulo = new Label("Salas Disponibles");
        
        TableView<Sala> tabla = new TableView<>();       
        TableColumn<Sala, String> colNum = new TableColumn<>("Numero");
        TableColumn<Sala, String> colPeli = new TableColumn<>("Pelicula");
        TableColumn<Sala, String> colTamaño = new TableColumn<>("Tamaño");
        TableColumn<Sala, String> colprecio = new TableColumn<>("Precio");        
        
        colNum.setCellValueFactory(p -> new SimpleStringProperty(String.valueOf(p.getValue().getNumero())));
        colPeli.setCellValueFactory(p-> new SimpleStringProperty(p.getValue().getPelicula()));
        colTamaño.setCellValueFactory(p -> {
            int filas = p.getValue().getButaca().length;
            int columnas = p.getValue().getButaca()[0].length;
            return new SimpleStringProperty(filas + " x " + columnas);
        });
        colprecio.setCellValueFactory(p -> new SimpleStringProperty("$" + p.getValue().getPrecio()));
        
        tabla.getColumns().addAll(colNum,colPeli,colTamaño,colprecio);
        tabla.getItems().addAll(controller.obtenerSalas());
        tabla.setPrefHeight(250);
        
        Button btnButacas = new Button("Ver Butacas");
        Button btnSalir = new Button("Salir");
        Label lblMsg = new Label();
        
        btnButacas.setOnAction(eh -> {
            Sala seleccionada = tabla.getSelectionModel().getSelectedItem();
            if(!controller.validarSeleccion(seleccionada)){
                lblMsg.setText("Selecciona una sala");
                return;
            }
            cineController.mostrarButacas(EmailCliente,seleccionada);
        });
        
        btnSalir.setOnAction(eh -> {cineController.mostrarLogin();});
        
        root.getChildren().addAll(titulo,tabla, btnButacas,btnSalir,lblMsg);

    }

    public VBox getRoot() {
        return root;
    }

    
}
