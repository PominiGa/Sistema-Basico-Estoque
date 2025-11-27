import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;

public class EstoqueScreen {

    public void start(Stage stage) {

        TextField codigoField = new TextField();
        codigoField.setPromptText("Código");

        TextField nomeField = new TextField();
        nomeField.setPromptText("Nome do item");

        TextField quantidadeField = new TextField();
        quantidadeField.setPromptText("Quantidade");

        TextField eanField = new TextField();
        eanField.setPromptText("EAN");

        Button addButton = new Button("Adicionar Item");


        ListView<String> lista = new ListView<>();
        atualizarLista(lista);


        TextField codigoQtdField = new TextField();
        codigoQtdField.setPromptText("Código do item");

        TextField valorQtdField = new TextField();
        valorQtdField.setPromptText("Quantidade");

        Button aumentarBtn = new Button("Aumentar Quantidade");
        Button diminuirBtn = new Button("Diminuir Quantidade");

        Label mensagem = new Label();


        addButton.setOnAction(e -> {
            try {
                String codigo = codigoField.getText();
                String nome = nomeField.getText();
                int quantidade = Integer.parseInt(quantidadeField.getText());
                int ean = Integer.parseInt(eanField.getText());

                EstoqueItens item = new EstoqueItens(codigo, nome, quantidade, ean);

                atualizarLista(lista);

                codigoField.clear();
                nomeField.clear();
                quantidadeField.clear();
                eanField.clear();
            } catch (Exception ex) {
                mensagem.setText("Erro ao adicionar item!");
            }
        });

        aumentarBtn.setOnAction(e -> {
            String codigo = codigoQtdField.getText();
            int valor;
            try {
                valor = Integer.parseInt(valorQtdField.getText());
            } catch (Exception ex) {
                mensagem.setText("Quantidade inválida!");
                return;
            }

            EstoqueItens item = buscarItemPorCodigo(codigo);
            if (item != null) {
                item.aumentarQuantidade(valor);
                mensagem.setText("Quantidade aumentada!");
                atualizarLista(lista);
            } else {
                mensagem.setText("Item não encontrado!");
            }

            codigoQtdField.clear();
            valorQtdField.clear();
        });

        diminuirBtn.setOnAction(e -> {
            String codigo = codigoQtdField.getText();
            int valor;
            try {
                valor = Integer.parseInt(valorQtdField.getText());
            } catch (Exception ex) {
                mensagem.setText("Quantidade inválida!");
                return;
            }

            EstoqueItens item = buscarItemPorCodigo(codigo);
            if (item != null) {
                if (item.getQuantidadeItem() >= valor) {
                    item.diminuirQuantidade(valor);
                    mensagem.setText("Quantidade diminuída!");
                } else {
                    mensagem.setText("Quantidade insuficiente!");
                }
                atualizarLista(lista);
            } else {
                mensagem.setText("Item não encontrado!");
            }

            codigoQtdField.clear();
            valorQtdField.clear();
        });
        Button cadastrarClienteBtn = new Button("Cadastrar Cliente");
        cadastrarClienteBtn.setOnAction(e -> {
            ArrayList<Cliente> clientes = ClienteDAO.carregar();
            new CadastroClienteScreen(clientes).start(new Stage());
        });

        Button registrarVendaBtn = new Button("Registrar Venda");
        registrarVendaBtn.setOnAction(e -> {
            ArrayList<Cliente> clientes = ClienteDAO.carregar();
            new VendasScreen(clientes).start(new Stage());
        });

        VBox layout = new VBox(10,
                codigoField, nomeField, quantidadeField, eanField, addButton,
                lista,
                codigoQtdField, valorQtdField, aumentarBtn, diminuirBtn, mensagem
        );


        layout.setStyle("-fx-padding: 20; -fx-alignment: center;");

        stage.setScene(new Scene(layout, 400, 500));
        stage.setTitle("Controle de Estoque");
        stage.show();

    }

    private void atualizarLista(ListView<String> lista) {
        lista.getItems().clear();
        for (EstoqueItens item : EstoqueItens.estoque) {
            lista.getItems().add(item.getCodigoItem() + " - " + item.getNomeItem() + " | Qtd: " + item.getQuantidadeItem());
        }
    }

    private EstoqueItens buscarItemPorCodigo(String codigo) {
        for (EstoqueItens item : EstoqueItens.estoque) {
            if (item.getCodigoItem().equals(codigo)) return item;
        }
        return null;
    }

}