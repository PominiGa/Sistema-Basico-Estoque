import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.ArrayList;

public class LoginScreen extends Application {

    private static ArrayList<User> usuarios = UserDAO.carregar();

    @Override
    public void start(Stage stage) {
        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        PasswordField senhaField = new PasswordField();
        senhaField.setPromptText("Senha");

        Label mensagem = new Label();

        Button loginBtn = new Button("Entrar");
        Button cadastrarBtn = new Button("Cadastrar novo usuário");

        loginBtn.setOnAction(e -> {
            String email = emailField.getText();
            String senha = senhaField.getText();

            boolean valido = usuarios.stream().anyMatch(u -> u.getEmail().equals(email) && u.getSenha().equals(senha));

            if (valido) {
                mensagem.setText("Login bem-sucedido!");
                EstoqueScreen estoqueScreen = new EstoqueScreen();
                estoqueScreen.start(new Stage());
                stage.close();
            } else {
                mensagem.setText("Email ou senha inválidos!");
            }
        });

        cadastrarBtn.setOnAction(e -> {
            new CadastroScreen(usuarios).start(new Stage());
        });

        VBox layout = new VBox(10, emailField, senhaField, loginBtn, cadastrarBtn, mensagem);
        layout.setStyle("-fx-padding: 20; -fx-alignment: center;");

        stage.setScene(new Scene(layout, 300, 200));
        stage.setTitle("Login");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
