package model;

import org.jsoup.HttpStatusException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import vo.Vacancy;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HabrCareerStrategy implements Strategy{
    public static final String URL_FORMAT = "https://career.habr.com/vacancies?page=%d&q=java+%s&type=all";
    @Override
    public List<Vacancy> getVacancies(String searchString) throws IOException {
        List<Vacancy> list = new ArrayList<>();
        int page = 0;
        while ( true ){
            try{
                Document doc = getDocument(searchString,page);
                Elements elementsHarbr = doc.select("div.vacancy-card");
                if (elementsHarbr.isEmpty()) {
                    System.out.println("На странице " + page + " нет вакансий");
                    break;
                }
                for (Element elem: elementsHarbr){
                    Element linkElement = elem.selectFirst("a.vacancy-card__backdrop-link");
                    String title = linkElement != null ? linkElement.attr("aria-label") : "Нет названия";
                    Element salaryElem = elem.selectFirst("h4[class='predicted-salary__title predicted-salary__title--margin-s']");
                    String salary = salaryElem != null ? salaryElem.text() : "Зарплата не указана";
                    Element cityElem = elem.selectFirst("span[class='chip-with-icon__text']");
                    String city = cityElem != null ? cityElem.text() : "Город не указан";
                    Element companyNameElem = elem.selectFirst("a[class='link-comp link-comp--appearance-dark']");
                    String companyName = companyNameElem != null ? companyNameElem.text() : "Без названия";
                    Element sitenameElem = elem.selectFirst("span[class='font-bold leading-md']");
                    String siteName = sitenameElem != null ? sitenameElem.text() : "Нет сайта";

                    Element urlElement = elem.selectFirst("a.vacancy-card__backdrop-link");
                    String url = urlElement != null ? "https://career.habr.com"+ urlElement.attr("href").toString() : "Нет URL";
                    list.add(new Vacancy(title, salary, city, companyName, siteName, url));

            }
            System.out.println("Страница " + page + " обработана, на странице " + elementsHarbr.size());
            page++;}
            catch (HttpStatusException e) {
                if (e.getStatusCode() == 404) {
                    System.out.println("Достигнут конец списка вакансий на странице " + page);
                    break;
                } else {
                    // Другая HTTP ошибка
                    e.printStackTrace();
                    break;
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
        return list;



    }





    public Document getDocument(String searchString, int page) throws IOException {
        String url = String.format(URL_FORMAT, page, searchString);
        return Jsoup.connect(url).get();
    }
}
