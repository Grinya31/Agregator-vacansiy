package view;


import view.View;
import vo.Vacancy;
import main.Controller;

import java.io.*;
import java.util.List;

public class HtmlView implements View {
    private Controller controller;
    private final String filePath = "./4.JavaCollections/src/" + this.getClass().getPackage().getName()+ "/vacancies.html";


    @Override
    public void update(List<Vacancy> vacancies) {
        try{
        String content = getUpdatedFileContent(vacancies);
        updateFile(content);}
        catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public void setController(Controller controller) {
        this.controller = controller;
    }

    @Override
    public void userCitySelectEmulationMethod() throws IOException {
        controller.onCitySelect("Красноярск");
    }

    private String getUpdatedFileContent(List<Vacancy> list) {
        return null;
    }

    private void updateFile(String content) {
        File file = new File(filePath);
        try
                (FileOutputStream fileOutputStream = new FileOutputStream(file)) {
                fileOutputStream.write(content.getBytes());
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}




