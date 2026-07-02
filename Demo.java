class Computer{
    public void playmusic()
    {
        System.out.println("music playing...");
    }
    public String getmeapen(int cost){
        if(cost>=10){
           return "pen";
        }else{
            return "not able to buy pen";
        }
    }
}

public class Demo{
public static void main(String a[]) {
    Computer obj = new Computer(); // reference create 
    obj.playmusic();
    String result=obj.getmeapen(10); //calling the method 
    System.out.println(result);
}
}