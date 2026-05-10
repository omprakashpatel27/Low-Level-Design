Design Cofeee Machine 

Functional Requirements : 
- user select type of coffee ( espresso, latte ... ) and get the coffee 
- system should display the coffee types 
- refill beans , milk 
- display the current status of coffee machine ( out of stock )

Non Functional Requirements : 
- Error Handling ( Coffee Beans not present , Milk is not present )
- Thread Safe (only one user at a time can get a coffee)
- Extensible : Should be easy to add new beverages ( Design Pattern , SOLID Principle )
- Logging / Monitoring 

Core Object and Relationship 
- Interface : Coffee , Implementation : Filter , Espresso, Latte, Milk 
- Class : CoffeeType 
- Class : Milk , Beans 

API and Class Members 
- API : /status , /display , /buyCoffee/{coffeeType} , /refill
= Coffee : prepare 
- CoffeeTypes : addCoffee, removeCoffee
- Milk : status
- Beans : status 

Deep Dive (Is code scalable , maintainable, follows solid principle, extensible ?)
-