package view;

import vo.Vacancy;
import main.Controller;

import java.io.IOException;
import java.util.List;

public interface View {
    void update(List<Vacancy> vacancies);
    void setController(Controller controller);

    void userCitySelectEmulationMethod() throws IOException;
}
