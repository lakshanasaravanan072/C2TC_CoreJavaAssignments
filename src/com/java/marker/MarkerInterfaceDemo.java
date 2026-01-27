package com.java.marker;

//Marker interface (no methods)
interface MyMarker {
}

//Class implementing marker interface
class Student implements MyMarker {
 String name = "Lakshana";
}

public class MarkerInterfaceDemo {

 public static void main(String[] args) {
     Student s = new Student();

     // Check whether object implements marker interface
     if (s instanceof MyMarker) {
         System.out.println("Marker interface is implemented.");
     } else {
         System.out.println("Marker interface is not implemented.");
     }
 }
}

