package models;
public interface Beverage {
    void prepare();
    String getName();
    int getRequiredBeans();
    int getRequiredMilk();
} 