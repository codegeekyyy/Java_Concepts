public class Inhert{
    public static void main(String a[]){
       Dog obj = new Dog();
       obj.eat();
       obj.bark();
    }
}
class Animal{
    public void eat(){
        System.out.println("animals eat food");
    }
    
}

class Dog extends Animal{
    public void bark(){
    System.out.println("dog barks");
}
}
