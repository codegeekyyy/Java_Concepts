// Compile time polymorphism - method overloading 
// public class Poly{
//     public static void main(String[] args){
//         Calculator calc = new Calculator();
//         int r1 = calc.add(2,3);
//         int r2 = calc.add(2,3,4);
//         System.out.println("result1 is " + r1);
//         System.out.println("result2 is " + r2);
//     }
// }

// class Calculator{
//     int add(int a, int b){
//         return a+b;
//     }
//     int add(int a, int b, int c){
//         return a+b+c;
//     }
// }


// Run time polymorphism - method overriding
public class Poly{
    public static void main(String[] args){
      Animal obj1 = new Dog();
      Animal obj2 = new Cat();
      obj1.sound();
      obj2.sound();
    }
    
}

class Animal{
    void sound(){
        System.out.println("animal makes sound");
    }
}

class Dog extends Animal{
    void sound(){
        System.out.println("dog barks");
    }
}

class Cat extends Animal{
    void sound(){
        System.out.println("cat meows");
    }
}