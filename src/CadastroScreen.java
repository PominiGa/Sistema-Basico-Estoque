import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.ArrayList;

public class CadastroScreen {

    private ArrayList<User> usuarios;

    public CadastroScreen(ArrayList<User> usuarios) {
        this.usuarios = usuarios;
    }

    public void start(Stage stage) {
        TextField nomeField = new TextField();
        nomeField.setPromptText("Nome");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        PasswordField senhaField = new PasswordField();
        senhaField.setPromptText("Senha");

        PasswordField confirmarSenhaField = new PasswordField();
        confirmarSenhaField.setPromptText("Confirme a senha"); // NOVO CAMPO

        Button cadastrarBtn = new Button("Cadastrar");
        Label mensagem = new Label();

        cadastrarBtn.setOnAction(e -> {
            String nome = nomeField.getText();
            String email = emailField.getText();
            String senha = senhaField.getText();
            String confirmarSenha = confirmarSenhaField.getText(); // pega a confirmação

            if (nome.isEmpty() || email.isEmpty() || senha.isEmpty() || confirmarSenha.isEmpty()) {
                mensagem.setText("Preencha todos os campos!");
                return;
            }

            if (!senha.equals(confirmarSenha)) {
                mensagem.setText("Senhas não conferem!");
                return;
            }

            boolean existe = usuarios.stream().anyMatch(u -> u.getEmail().equals(email));
            if (existe) {
                mensagem.setText("Email já cadastrado!");
            } else {
                usuarios.add(new User(nome, email, senha));
                UserDAO.salvar(usuarios);
                mensagem.setText("Usuário cadastrado com sucesso!");
                nomeField.clear();
                emailField.clear();
                senhaField.clear();
                confirmarSenhaField.clear(); // limpa confirmação
            }
        });

        VBox layout = new VBox(10, nomeField, emailField, senhaField, confirmarSenhaField, cadastrarBtn, mensagem);
        layout.setStyle("-fx-padding: 20; -fx-alignment: center;");

        stage.setScene(new Scene(layout, 300, 300));
        stage.setTitle("Cadastro de Usuário");
        stage.show();
    }
}
