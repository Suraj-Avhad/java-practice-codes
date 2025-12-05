package javaA;

abstract class Parent{
    public Parent(){
        System.out.println("Mai Parent class ka constructor hoon");
    }
    public void sayHello(){
        System.out.println("Hello");
    }
    abstract public void greet();
    abstract public void greet2();
}

class Child extends Parent{
    @Override
    public void greet(){
        System.out.println("Good morning");
    }
    @Override
    public void greet2(){
        System.out.println("Good afternoon");
    }
}


public class Abstract {
    public static void main(String[] args) {
        //Parent p = new Parent(); -- error( Abstract classes ka object nhi ban sakta )
        Child c = new Child();
        c.greet();
        c.greet2();
        
    }
}
