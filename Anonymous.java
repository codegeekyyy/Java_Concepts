class A {
    public void show(){
        System.out.println("new class");
    }
}

public class Anonymous {
  public static void main(String[] args){
    A obj = new A(){
        public void show(){
            System.out.println("this is a Anonymous  class");
        }
    };
    obj.show();
  }
}