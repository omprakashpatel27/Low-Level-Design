package models;

public class Cuppuccino implements Beverage {

    public static final String NAME = "Cuppuccino";
    public static final int REQUIRED_BEANS = 9;
    public static final int REQUIRED_MILK = 150;

    @Override
    public String getName() {
        return NAME;
    }
    
    @Override
    public void prepare() {
        System.out.println("Preparing " + NAME + "...");
        System.out.print("Adding beans and milk....");
        try {
            Thread.sleep(4500); // 4.5 seconds brewing time
        } catch (InterruptedException e) {
            System.out.println("Interrupted while preparing " + NAME);
            Thread.currentThread().interrupt();
        }
        System.out.println(NAME + " is ready!");
    }

    @Override
    public int getRequiredBeans() {
        return REQUIRED_BEANS;
    }

    @Override
    public int getRequiredMilk() {
       return REQUIRED_MILK;
    }
}
