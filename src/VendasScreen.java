import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;

public class VendasScreen {

    public VendasScreen(ArrayList<Cliente> clientes) {
    }

    public void start(Stage stage) {
        ArrayList<Cliente> clientes = ClienteDAO.carregar();
        ArrayList<EstoqueItens> itens = EstoqueDAO.carregar();

        ComboBox<String> clienteCombo = new ComboBox<>();
        for (Cliente c : clientes) clienteCombo.getItems().add(c.getNome() + " - " + c.getEmail());

        ComboBox<String> itemCombo = new ComboBox<>();
        for (EstoqueItens it : itens) itemCombo.getItems().add(it.getCodigoItem() + " - " + it.getNomeItem());

        TextField quantidadeField = new TextField();
        quantidadeField.setPromptText("Quantidade");

        Button venderBtn = new Button("Registrar Venda");
        Label mensagem = new Label();

        venderBtn.setOnAction(e -> {
            String clienteSelecionado = clienteCombo.getValue();
            String itemSelecionado = itemCombo.getValue();
            if (clienteSelecionado == null || itemSelecionado == null || quantidadeField.getText().isEmpty()) {
                mensagem.setText("Preencha todos os campos!");
                return;
            }

            int qtd;
            try {
                qtd = Integer.parseInt(quantidadeField.getText());
            } catch (NumberFormatException ex) {
                mensagem.setText("Quantidade inválida!");
                return;
            }

            String codigoItem = itemSelecionado.split(" - ")[0];
            EstoqueItens item = null;
            for (EstoqueItens i : itens) {
                if (i.getCodigoItem().equals(codigoItem)) { item = i; break; }
            }

            if (item == null) { mensagem.setText("Item não encontrado!"); return; }
            if (item.getQuantidadeItem() < qtd) { mensagem.setText("Quantidade insuficiente!"); return; }

            item.diminuirQuantidade(qtd);
            EstoqueDAO.salvar(itens); // salva o estoque atualizado
            mensagem.setText("Venda registrada para " + clienteCombo.getValue() + " — Estoque atualizado.");
            quantidadeField.clear();
        });

        VBox layout = new VBox(10,
                new Label("Cliente:"), clienteCombo,
                new Label("Item:"), itemCombo,
                quantidadeField, venderBtn, mensagem
        );
        layout.setStyle("-fx-padding: 18; -fx-alignment: center-left;");

        stage.setScene(new Scene(layout, 380, 300));
        stage.setTitle("Registrar Venda");
        stage.show();
    }
}
