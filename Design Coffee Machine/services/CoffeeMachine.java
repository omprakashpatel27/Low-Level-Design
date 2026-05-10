package services;

import models.*;

public class CoffeeMachine {

    private InventoryMangementService inventoryMangementService;
    private BeverageService beverageService;

    public CoffeeMachine(InventoryMangementService inventoryMangementService, BeverageService beverageService) {
        this.inventoryMangementService = inventoryMangementService;
        this.beverageService = beverageService;
    }

    public void displayCoffeeMenu() {
        // Display available beverages
        for(Beverage beverage : beverageService.beverages) {
            System.out.println(beverage.getName());
        }
    }

    public void prepareBeverage(String beverageName) {
        // Find the beverage by name
        Beverage beverageToPrepare = null;
        for(Beverage beverage : beverageService.beverages) {
            if(beverage.getName().equalsIgnoreCase(beverageName)) {
                beverageToPrepare = beverage;
                break;
            }
        }

        if(beverageToPrepare == null) {
            System.out.println("Beverage not found!");
            return;
        }

        // Check if ingredients are sufficient
        if(inventoryMangementService.isSufficientMilkAvailable(beverageToPrepare.getRequiredMilk()) &&
           inventoryMangementService.isSufficientBeansAvailable(beverageToPrepare.getRequiredBeans())) {
            // Prepare the beverage
            beverageToPrepare.prepare();
            // Update inventory
            inventoryMangementService.removeBeans(beverageToPrepare.getRequiredBeans());
            inventoryMangementService.removeMilk(beverageToPrepare.getRequiredMilk());
            System.out.println(beverageName + " is prepared!");
        } else {
            System.out.println("Insufficient ingredients to prepare " + beverageName);
        }
    }

    public void refillInventory(int milkQuantity, int beanQuantity) {
        inventoryMangementService.addMilk(milkQuantity);
        inventoryMangementService.addBeans(beanQuantity);
        System.out.println("Inventory refilled: " + milkQuantity + "ml of milk and " + beanQuantity + "g of beans added.");
    }

}
