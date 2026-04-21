package org.example.drugidomaci.domain;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TotalOrders {
    private static TotalOrders instance;

    private Map<String, Integer> mealAndQuantity = new HashMap<>();
    private List<String> day = new ArrayList<>();

    private TotalOrders(){
        day.add("Ponedeljak");
        day.add("Utorak");
        day.add("Sreda");
        day.add("Cetvrtak");
        day.add("Petak");
    }
    public static synchronized TotalOrders getInstance() {
        if (instance == null) {
            instance = new TotalOrders();
        }
        return instance;
    }

    public Map<String, Integer> getMealAndQuantity() {
        return mealAndQuantity;
    }

    public void addToMap(String meal){
        if(getMealAndQuantity().get(meal) == null){
            getMealAndQuantity().put(meal, 1);
        }else {
            int val = getMealAndQuantity().get(meal);
            val++;
            getMealAndQuantity().put(meal, val);
        }
    }

    public List<String> getDay() {
        return day;
    }


    public void clearAll(){
        mealAndQuantity.clear();
    }
}
