public class Example1 {
    public static void main(String[] args) {
         Student s1 = new Student();
         s1.introduce("Shashwat" , 21);

         

    }

    static{
       System.out.println("awesome");
    }
}

class Student{
    String Name ; 
    int age ; 

    void introduce(String name , int age){
        System.out.println("my name is "+name+" and my age is "+ age);
    }
    static void fun(){
        System.out.println("Fun");
    }
    
    static{
      System.out.println("cool");
    }
    static{
       System.out.println("nice");
    }
}

 