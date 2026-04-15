package view;

import vo.Vacancy;
import main.Controller;

import java.util.List;

public class HtmlView implements View {
    private Controller controller;
    @Override
    public void update(List<Vacancy> vacancies) { for ( Vacancy vacancy : vacancies){ System.out.println(vacancy);}

    }

    @Override
    public void setController(Controller controller) { this.controller = controller;}

    }

