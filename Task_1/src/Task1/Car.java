package Task1;

class vehicle {
    String brand;

    vehicle(String name) {
        this.brand = name;
    }
}

public class Car extends vehicle{
	String model;

    Car(String brand, String model) {
        super(brand); 
        this.model = model;
    }
    void display() {
    	System.out.println("Brand:"+brand);
    	System.out.println("Model:"+model);
    }

    public static void main(String[] args) {
        Car c =new Car("Tata","Nexon");
        c.display();
    }


}
