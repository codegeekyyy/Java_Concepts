final class Calc{
    public void show(){
        System.out.println("in Calc Show");
    }
    public void add(int a, int b){
        System.out.println(a+b);
    }
}

class AdvCalc extends Calc{
    public void sub(int a, int b){
        System.out.println(a-b);
    }
}

public class Fin{
    public static void main(String[] args){
        
    }
}