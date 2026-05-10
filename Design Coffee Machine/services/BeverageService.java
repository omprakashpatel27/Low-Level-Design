package services;

import java.util.ArrayList;
import java.util.List;

import models.Beverage;

public class BeverageService {
    List<Beverage> beverages;

    public BeverageService() {
        beverages = new ArrayList<>();
    }

    public synchronized void addBeverage(Beverage beverage) {
        beverages.add(beverage);
    }

    public synchronized void removeBeverage(Beverage beverage) {
        beverages.remove(beverage);
    }
}
