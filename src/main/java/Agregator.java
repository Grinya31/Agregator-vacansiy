import model.Provider;

import java.nio.file.Path;

public class Agregator {
    public static void main(String[] args) {
        Provider provider = new Provider(null);
        Controller controller = new Controller(provider);
        System.out.println(controller.toString());

    }
}
