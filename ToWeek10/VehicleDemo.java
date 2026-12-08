package ToWeek10;


class Vehicle
{
    public void start()
    {
        System.out.println("The vehicle is starting...");
    }
    public Vehicle()
    {
        
    }
}
class Car extends Vehicle
{
    public void honk()
    {
        
    }
    public Car()
    {
        System.out.println("The car honks: Beep beep!");
    }
}
class Bike extends Vehicle
{
    public void ringBell()
    {
        
    }
    public Bike()
    {
        System.out.println("The bike rings its bell: Ring ring!");
    }
}

public class VehicleDemo 
{
    public static void main(String[] v)
    {   
        /*  Note: I think I must be missing something, the example code given
            in the assignment makes 0 sense with having to call methods and
            also have constructors with a object creation message. There 
            will always be too many messages, so it must be one or the other.
            That's my logic. A for effort...? I've spent multiple days trying
            to figure out how to do it with constructors & methods.
        */

        // using 1 anon object to call a method and constructor via creation & call.
        new Car().start();
        
        // creating an object to access a constructor then calling a method from the parent class by using the object.
        Bike cycle = new Bike();
        cycle.start();
        
        
    }
    
}
