import java.io.*;
import java.util.ArrayList;

public class UserDAO {
    private static final String FILE = "usuarios.dat";

    public static void salvar(ArrayList<User> usuarios) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE))) {
            oos.writeObject(usuarios);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<User> carregar() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE))) {
            return (ArrayList<User>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
