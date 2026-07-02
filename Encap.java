public class Encap{
    public static void main(String a[]){
        
        Car obj = new Car();
        
        // Setting values using Setter methods (Encapsulation)
        obj.setSpeed(50);
        obj.setColour("red");
        
        // Getting values using Getter methods (Encapsulation)
        System.out.println("Car Color: " + obj.getColour());
        System.out.println("Car Speed: " + obj.getSpeed());
        
        obj.drive();
    }
}

class Car{
    // 1. Private variables (Data hiding)
    private int speed;
    private String colour;
    
    void drive(){
        System.out.println("driving...");
    }
    
    // 2. Public Getter and Setter for Speed
    public int getSpeed() {
        return speed;
    }
    public void setSpeed(int speed) {
        this.speed = speed; // "this" refers to the current class variable
    }

    // 3. Public Getter and Setter for Colour
    public void setColour(String colour){
        this.colour = colour;
    }
    public String getColour(){
        return colour;
    }
}
