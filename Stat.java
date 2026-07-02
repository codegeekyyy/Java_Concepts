class Emp{
  int eid;
  int salary;
  static String ceo;   //now this property is common for all by the help of static variable 


  public void show(){
    System.out.println(eid + " " + salary + " " + ceo);
  }
}

public class Stat{
  public static void main(String[] args){ 
    Emp deep = new Emp();
    deep.eid = 8;
    deep.salary = 90000;
    Emp.ceo = "deep";
    Emp navin = new Emp();
    navin.eid = 9;
    navin.salary = 100000;
    Emp.ceo = "rahul";

    deep.show();
    navin.show();
  }
}