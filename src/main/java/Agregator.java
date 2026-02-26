import model.HHStrategy;
import model.Provider;

import java.nio.file.Path;

public class Agregator {
    public static void main(String[] args) {
        Provider provider = new Provider(new HHStrategy());
        Controller controller = new Controller(provider);
        controller.scan();

    }
}
