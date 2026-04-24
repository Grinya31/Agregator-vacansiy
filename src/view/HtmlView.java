package view;


import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import view.View;
import vo.Vacancy;
import main.Controller;

import java.io.*;
import java.util.List;

public class HtmlView implements View {
    private Controller controller;
    private final String filePath = "src/view/vacancies.html";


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
    private String getUpdatedFileContent(List<Vacancy> vacancies) {
        try {
            Document doc = getDocument();

            // Находим шаблон (только класс template)
            Element templateRow = doc.selectFirst("[class*='template']");


            // Создаём копию шаблона и очищаем
            Element cleanTemplate = templateRow.clone();
            cleanTemplate.removeAttr("style");
            cleanTemplate.removeClass("template");
            cleanTemplate.addClass("vacancy");  // Добавляем класс vacancy

            // Находим tbody
            Element tbody = doc.selectFirst("tbody");



            // Удаляем только старые вакансии (с классом vacancy, но не template)
            Elements oldVacancies = doc.select(".vacancy:not(.template)");
            oldVacancies.remove();

            // Добавляем новые вакансии
            for (Vacancy vacancy : vacancies) {
                Element newRow = cleanTemplate.clone();

                // Заполняем ссылку и название
                Element link = newRow.selectFirst("a");
                if (link != null) {
                    link.text(vacancy.getTitle());  // Текст ссылки (название вакансии)
                    link.attr("href", vacancy.getUrl());  // URL для перехода

                }

                // Заполняем город
                Element city = newRow.selectFirst(".city");
                if (city != null) {
                    city.text(vacancy.getCity());
                }

                // Заполняем компанию
                Element company = newRow.selectFirst(".companyName");
                if (company != null) {
                    company.text(vacancy.getCompanyName());
                }

                // Заполняем зарплату
                Element salary = newRow.selectFirst(".salary");
                if (salary != null) {
                    salary.text(vacancy.getSalary());
                }

                tbody.appendChild(newRow);
            }

            return doc.html();

        } catch (IOException e) {
            e.printStackTrace();
            return "Some exception occurred";
        }
    }


    private void updateFile(String content) {
        File inputfile = new File(filePath);
        try
                (FileOutputStream fileOutputStream = new FileOutputStream(inputfile)) {
                fileOutputStream.write(content.getBytes());
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    protected Document getDocument() throws IOException{
        File newfile = new File(filePath);
        return Jsoup.parse(newfile,"UTF-8");
    }
}




