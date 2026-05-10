package services;

public class InventoryMangementService {
    private int milkQuantity;
    private int beanQuantity;

    public InventoryMangementService() {
        this.milkQuantity = 0;
        this.beanQuantity = 0;
    }

    public synchronized void addMilk(int quantity) {
        this.milkQuantity += quantity;
    }
    public synchronized void addBeans(int quantity) {
        this.beanQuantity += quantity;
    }

    public synchronized void removeMilk(int quantity) {
        if(this.milkQuantity < quantity) {
            throw new IllegalArgumentException("Not enough milk in inventory");
        }
        this.milkQuantity -= quantity;
    }
    
    public synchronized void removeBeans(int quantity) {
        if(this.beanQuantity < quantity) {
            throw new IllegalArgumentException("Not enough beans in inventory");
        }
        this.beanQuantity -= quantity;
    }

    public synchronized boolean isSufficientMilkAvailable(int requiredMilk) {
        return this.milkQuantity >= requiredMilk;
    }

    public synchronized boolean isSufficientBeansAvailable(int requiredBeans) {
        return this.beanQuantity >= requiredBeans;
    }
}