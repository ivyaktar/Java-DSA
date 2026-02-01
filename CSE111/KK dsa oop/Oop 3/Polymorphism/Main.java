package com.kunal.properties.polymorphism;

public class Main {
    public static void main(String[] args) {
        Shapes shape = new Shapes();
        Shapes circle = new Circle();
        Shapes square = new Square();// reference type var= new object() 
        // compile e reference class e oi method thaklei o eruntime e o child/right hand er jinish e run kore child e na thakle parent.
        Shapes a1= (Shapes)circle;
        circle.area();
        shape.area();
        
    }
}
