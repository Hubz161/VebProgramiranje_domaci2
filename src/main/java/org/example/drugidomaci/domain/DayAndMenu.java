package org.example.drugidomaci.domain;

import java.util.ArrayList;
import java.util.List;

public class DayAndMenu {
    private String day;
    private ArrayList<String> listOFMeals;
    private int selectedMealIndex;

    public DayAndMenu(String day, ArrayList<String> listOFMeals){
        this.day=day;
        this.listOFMeals=listOFMeals;

    }

    public String getDay() {
        return day;
    }


    public ArrayList<String> getListOFMeals() {
        return listOFMeals;
    }

    public int getSelectedMealIndex() {
        return selectedMealIndex;
    }

    public void setSelectedMealIndex(int selectedMealIndex) {
        this.selectedMealIndex = selectedMealIndex;
    }
}
