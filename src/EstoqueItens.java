import java.io.Serializable;
import java.util.ArrayList;

public class EstoqueItens implements Serializable {
    private String codigoItem;
    private String nomeItem;
    private int quantidadeItem;
    private int eanItem;

    public static ArrayList<EstoqueItens> estoque = EstoqueDAO.carregar();

    public EstoqueItens(String codigoItem, String nomeItem, int quantidadeItem, int eanItem) {
        this.codigoItem = codigoItem;
        this.nomeItem = nomeItem;
        this.quantidadeItem = quantidadeItem;
        this.eanItem = eanItem;
        estoque.add(this);
        EstoqueDAO.salvar(estoque);
    }

    public String getCodigoItem() { return codigoItem; }
    public String getNomeItem() { return nomeItem; }
    public int getQuantidadeItem() { return quantidadeItem; }
    public int getEanItem() { return eanItem; }

    public void aumentarQuantidade(int valor) { quantidadeItem += valor; EstoqueDAO.salvar(estoque); }
    public void diminuirQuantidade(int valor) { quantidadeItem -= valor; EstoqueDAO.salvar(estoque); }
}
