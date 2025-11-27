import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.ArrayList;

public class CadastroClienteScreen {

    private ArrayList<Cliente> clientes;

    public CadastroClienteScreen(ArrayList<Cliente> clientes) {
        this.clientes = (clientes == null) ? ClienteDAO.carregar() : clientes;
    }

    public void start(Stage stage) {
        stage.initModality(Modality.APPLICATION_MODAL);

        TextField nomeField = new TextField();
        nomeField.setPromptText("Nome");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        TextField telefoneField = new TextField();
        telefoneField.setPromptText("Telefone");

        Button cadastrarBtn = new Button("Cadastrar Cliente");
        Button fecharBtn = new Button("Fechar");
        Label mensagem = new Label();

        ListView<String> listaView = new ListView<>();
        atualizarListaView(listaView);

        cadastrarBtn.setOnAction(e -> {
            String nome = nomeField.getText().trim();
            String email = emailField.getText().trim();
            String telefone = telefoneField.getText().trim();

            if (nome.isEmpty() || email.isEmpty() || telefone.isEmpty()) {
                mensagem.setText("Preencha todos os campos!");
                return;
            }
            boolean existe = clientes.stream().anyMatch(c -> c.getEmail().equalsIgnoreCase(email));
            if (existe) {
                mensagem.setText("Email já cadastrado!");
                return;
            }

            Cliente novo = new Cliente(nome, email, telefone);
            clientes.add(novo);
            ClienteDAO.salvar(clientes);
            mensagem.setText("Cliente cadastrado com sucesso!");
            nomeField.clear();
            emailField.clear();
            telefoneField.clear();
            atualizarListaView(listaView);
        });

        fecharBtn.setOnAction(e -> stage.close());

        VBox layout = new VBox(8,
                new Label("Nome:"), nomeField,
                new Label("Email:"), emailField,
                new Label("Telefone:"), telefoneField,
                cadastrarBtn, mensagem,
                new Label("Clientes cadastrados:"), listaView,
                fecharBtn
        );
        layout.setStyle("-fx-padding: 12; -fx-alignment: center-left;");

        stage.setScene(new Scene(layout, 360, 480));
        stage.setTitle("Cadastro de Cliente");
        stage.show();
    }

    private void atualizarListaView(ListView<String> lv) {
        lv.getItems().clear();
        for (Cliente c : clientes) {
            lv.getItems().add(c.toString());
        }
    }
}
