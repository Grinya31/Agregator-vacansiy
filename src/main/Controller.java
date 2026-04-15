package main;
import model.Provider;
import vo.Vacancy;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Controller {
    private final Provider[] providers;

    public Controller(Provider... providers){
        if (providers.length == 0 ){ throw new IllegalArgumentException();}
        this.providers = providers;
    }

    @Override
    public String toString() {
        return "Controller{" +
                "providers=" + Arrays.toString(providers) +
                '}';
    }

    public void scan() {
        try{
        List<Vacancy> list = new ArrayList<>();
        for (Provider provider : providers){
            list.addAll(provider.getJavaVacancies("Москва"));}
        System.out.println(list.size());}
        catch (NullPointerException e) { System.out.println(Collections.emptyList());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
