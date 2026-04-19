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

public class HHStrategy implements Strategy {
    public static final String URL_FORMAT = "https://hh.ru/search/vacancy?text=Java+%s&page=%d";

    @Override
    public List<Vacancy> getVacancies(String searchString) {
        List<Vacancy> list = new ArrayList<>();
        int page = 0;
        while (true) {
            try {

                Document document = getDocument(searchString, page);

                Elements listElements = document.select("div[data-qa='vacancy-serp__vacancy']");
                if (listElements.isEmpty()) {
                    System.out.println("На странице " + page + " нет вакансий");
                    break;
                }
                for (Element elem : listElements) {
                    Element titleElem = elem.selectFirst("span[data-qa='serp-item__title-text']");
                    String title = titleElem != null ? titleElem.text() : "Нет названия";
                    Element salaryElem = elem.selectFirst("span[class='magritte-text___pbpft_5-0-1 magritte-text_style-primary___AQ7MW_5-0-1 magritte-text_typography-label-1-regular___pi3R-_5-0-1']");
                    String salary = salaryElem != null ? titleElem.text() : "Зарплата не указана";
                    Element cityElem = elem.selectFirst("span[data-qa='vacancy-serp__vacancy-address']");
                    String city = cityElem != null ? cityElem.text() : "Город не указан";
                    Element companyNameElem = elem.selectFirst("span[data-qa='vacancy-serp__vacancy-employer-text']");
                    String companyName = companyNameElem != null ? companyNameElem.text() : "Без названия";
                    Element sitenameElem = elem.selectFirst("div[class='magritte-text___pbpft_5-0-1 magritte-text_max-lines___iNa8I_5-0-1 magritte-text_style-primary___AQ7MW_5-0-1 magritte-text_typography-paragraph-2-regular___VO638_5-0-1']");
                    String siteName = sitenameElem != null ? sitenameElem.text() : "Нет сайта";
                    Element urlElement = elem.selectFirst("a[class='magritte-link___b4rEM_7-1-12 magritte-link_mode_primary___l6una_7-1-12 magritte-link_style_neutral___iqoW0_7-1-12 magritte-link_enable-visited___Biyib_7-1-12']");
                    String url = urlElement != null ? urlElement.attr("href").toString() : "Нет URL";
                    list.add(new Vacancy(title, salary, city, companyName, siteName, url));


                }
                System.out.println("Страница " + page + " обработана, на странице " + listElements.size());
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
    protected Document getDocument( String search, int page) throws IOException {
       return Jsoup.connect(String.format(URL_FORMAT,search,page)).userAgent("Mozilla/5.0 " +
                "(Linux; Android 6.0; Nexus 5 Build/MRA58N) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/146.0.0.0 Mobile Safari/537.36")
                .referrer("https://hh.ru/").get();
    }
}
