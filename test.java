class A{
    void f(){
        System.out.println("Print");
        System.out.println("Display");
    }
    void f(int n){
        System.out.println("Hello");
    }
    void f(double n){
        System.out.println("Nitin");
    }
    void f(int a, int b){
        System.out.println("Bholu");
    }
    void f(int a, double b, int e){
        System.out.println("Ritesh");
    }
    void f(int a, int b, double c){
System.out.println("Mummy");
    }
}

class B{
    void f(){
        System.out.println("Aman");
    }
}

class Main{
    public static void main(String[]args){
        new A().f();
        new A().f();   // dont do duplicate method...it ruins method overloading..ruins polymorphism
        new A().f(5);
        new A().f(7.);
        new A().f(1,3);
        new B().f(); //diff class same method name...no overloading 
        new A().f(1, 1, 1.6);
        new A().f(1, 1.6,1);
    }
}



//polymorphism
//checked at compile time hence compile time polymorphism
//same method name in same class
//so how compiler knows which method to run?? 
//diff parameter
//diff datatype, diff number of parameters,diff order if same datatypes and same number of parameter