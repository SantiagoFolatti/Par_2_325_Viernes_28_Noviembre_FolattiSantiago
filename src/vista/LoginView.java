package vista;

import controlador.CineController;
import controlador.LoginController;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import modelo.Cliente;

public class LoginView {
    private VBox root;

    public LoginView(CineController cineController,LoginController controller) {
        root = new VBox(20);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        Label titulo = new Label("BIENVENIDO AL CINE UTN");

        TextField textNombre = new TextField();
        textNombre.setPromptText("Nombre de usuario");

        TextField textEmail = new TextField();
        textEmail.setPromptText("Email");

        PasswordField txtContra = new PasswordField();
        txtContra.setPromptText("Contraseña");

        Button btnLogin = new Button("Ingresar");
        Button btnRegistro = new Button("Registrarse");
        Label lblMsg = new Label();

        btnLogin.setOnAction(eh -> {
            String nombre = textNombre.getText().trim();           
            String email = textEmail.getText().trim();            
            String contra = txtContra.getText().trim();  
        
            if (nombre.isEmpty() || email.isEmpty() || contra.isEmpty()){
                lblMsg.setText("Complete todos los campos");
                return;
            }
            
            Cliente c = controller.login(email, contra,nombre);
            
            if (c != null) {
                lblMsg.setText("Ingreso exitoso. Bienvenido, " + c.getNombre() + "!");
                cineController.mostrarSalas(c.getEmail());
            } else {
                lblMsg.setText("Usuario o contraseña incorrectos.");
            }
        });


        btnRegistro.setOnAction(e -> {  
            String nombre = textNombre.getText().trim();           
            String email = textEmail.getText().trim();            
            String contra = txtContra.getText().trim();
            
            if (nombre.isEmpty() || email.isEmpty() || contra.isEmpty()){
                lblMsg.setText("Complete todos los campos");
                return;
            } 
            boolean registro = controller.registrar(nombre, email, contra);

            
            if (registro) {
                lblMsg.setText("Registrado correctamente. Ahora podés ingresar.");
                textNombre.clear();
                textEmail.clear();
                txtContra.clear();
            } else {
                lblMsg.setText("Usuario ya registrado.");
            }
        });


        root.getChildren().addAll(titulo,textNombre,textEmail,txtContra,btnLogin,btnRegistro,lblMsg);
    }

    public VBox getRoot() {
        return root;
    }
}
