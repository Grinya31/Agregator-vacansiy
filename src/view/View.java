package view;

import vo.Vacancy;
import main.Controller;
import java.util.List;

public interface View {
    void update(List<Vacancy> vacancies);
    void setController(Controller controller);
}
