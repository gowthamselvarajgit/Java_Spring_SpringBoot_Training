abstract class Bike {
    String brand;
    int wheels;

    public Bike(String brand){
        this.brand = brand;
        this.wheels = 2;
    }

    public abstract void wheelType();
    public abstract void engineType();
    public abstract void buildMaterial();
    public abstract void bikeType();

    public void displayDetails(){
        System.out.println("Brand: " + this.brand);
        System.out.println("Wheels: " + this.wheels);
    }
}

class RoyalEnfield extends Bike{
    public RoyalEnfield(){
        super("Royal Enfield");
        System.out.println("Royal Enfield");
    }

    @Override
    public void wheelType(){
        System.out.println("Wheel Type: Tube Less Tyre");
    }

    @Override
    public void engineType(){
        System.out.println("Engine Type: Four Stroke Engine");
    }

    @Override
    public void buildMaterial(){
        System.out.println("Build Material: Metal");
    }

    @Override
    public void bikeType(){
        System.out.println("Bike Type: Classic 350");
    }
}

class Jawa extends Bike{
    public Jawa(){
        super("Jawa");
    }

     @Override
    public void wheelType(){
        System.out.println("Wheel Type: Tube Less Tyre");
    }

    @Override
    public void engineType(){
        System.out.println("Engine Type: Four Stroke Engine");
    }

    @Override
    public void buildMaterial(){
        System.out.println("Build Material: Metal");
    }

    @Override
    public void bikeType(){
        System.out.println("Bike Type: Adventure 350");
    }
}


public class AbstractClassDemo {
    public static void main(String[] args) {
        Bike bike1 = new RoyalEnfield();
        Bike bike2 = new Jawa();

        bike1.displayDetails();
        bike1.wheelType();
        bike1.buildMaterial();
        bike1.bikeType();
        bike1.engineType();

        bike2.displayDetails();
        bike2.wheelType();
        bike2.buildMaterial();
        bike2.bikeType();
        bike2.engineType();

    }
}
