import services.*;
import models.*;


public class Application { 
    public static void main(String[] args) {
        InventoryMangementService inventoryMangementService = new InventoryMangementService();
        BeverageService beverageService = new BeverageService();   
        
        beverageService.addBeverage(new Cuppuccino());
        beverageService.addBeverage(new Espresso());
        beverageService.addBeverage(new Latte());

        inventoryMangementService.addBeans(500);
        inventoryMangementService.addMilk(500);

        CoffeeMachine coffeeMachine = new CoffeeMachine(inventoryMangementService, beverageService);

        coffeeMachine.displayCoffeeMenu();
        coffeeMachine.prepareBeverage("Cuppuccino");
    }
}