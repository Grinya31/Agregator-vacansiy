package view;


import view.View;
import vo.Vacancy;
import main.Controller;

import java.io.IOException;
import java.util.List;

public class HtmlView implements View {
    private Controller controller;
    @Override
    public void update(List<Vacancy> vacancies) { for ( Vacancy vacancy : vacancies){
        System.out.println(vacancy.getTitle());}
        System.out.println(vacancies.size());

    }

    @Override
    public void setController(Controller controller) { this.controller = controller;}

    @Override
    public void userCitySelectEmulationMethod() throws IOException { controller.onCitySelect("Красноярск");};}



