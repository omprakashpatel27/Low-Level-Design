package models;
public class Espresso implements Beverage {
    public static final String NAME = "Espresso";
    public static final int REQUIRED_BEANS = 10;
    public static final int REQUIRED_MILK = 0;

    @Override
    public String getName() {
        return NAME;
    }
    
    @Override
    public void prepare() {
        System.out.println("Preparing " + NAME + "...");
        System.out.print("Adding beans ....");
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
