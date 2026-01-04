class test3 {
   
    static void show(){
        System.out.println("Hello");
    }
    static void demo(){
      System.out.println("Hello demo");
    }
    static void main(){
System.out.println("hello main");        
    }

    public static void main(String...args){
        show();
        demo();
        test3.main();
    }
}

class A{
    public static void main(String[]args){
        test3.show();
    }
}


// class Main{
//     public static void main(String...args){
//         test3.show();

//     }
// }
