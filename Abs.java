public class Abs {
    public static void main(String[] args) {
        
        // 1. You CANNOT create an object of an abstract class directly:
        // Plane p = new Plane(); // ❌ This will cause a compile error!
        
        // 2. You CAN create an object of the subclass (PassengerPlane)
        PassengerPlane pPlane = new PassengerPlane();
        pPlane.takeOff(); // Calls the inherited concrete method
        pPlane.fly();     // Calls the implemented abstract method
        
        System.out.println("-----------------");

        // 3. You can use the abstract class as a Reference Type (Polymorphism):
        Plane p = new PassengerPlane();
        p.takeOff();
        p.fly();
    }
}

// An abstract class cannot be instantiated (no 'new Plane()')
abstract class Plane {
    
    // Concrete method (has a body): All planes take off the same way.
    public void takeOff() {
        System.out.println("Plane is taking off...");
    }
    
    // Abstract method (NO body): We don't know how a generic Plane flies.
    // Every subclass MUST define its own way of flying.
    abstract void fly();
}

// Concrete subclass: MUST implement/define the 'fly' method
class PassengerPlane extends Plane {
    
    // Implementing the abstract method
    @Override
    void fly() {
        System.out.println("Passenger plane is flying at a medium altitude");
    }
}
