import java.io.*;
import java.util.ArrayList;

public class EstoqueDAO {
    private static final String FILE = "estoque.dat";

    public static void salvar(ArrayList<EstoqueItens> estoque) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE))) {
            oos.writeObject(estoque);
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static ArrayList<EstoqueItens> carregar() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE))) {
            return (ArrayList<EstoqueItens>) ois.readObject();
        } catch (Exception e) { return new ArrayList<>(); }
    }
}
