import main.Controller;
import model.HHStrategy;
import model.HabrCareerStrategy;
import model.Model;
import model.Provider;
import view.HtmlView;
import view.View;

import java.io.IOException;
import java.nio.file.Path;

public class Agregator {
    public static void main(String[] args) throws IOException {
        Provider provider = new Provider(new HabrCareerStrategy());
        View view = new HtmlView();
        Model model = new Model(view,provider);
        Controller controller = new Controller(model);
        view.setController(controller);
        view.userCitySelectEmulationMethod();

    }
}
