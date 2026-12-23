
# Vehicle Management System

A. Project Overview

The Vehicle Management System is a Java application
developed to demonstrate object-oriented programming
principles.

The system manages three types of vehicles:
Car, Motorcycle, and Truck.

It demonstrates inheritance, abstraction, polymorphism,
method overriding, and aggregation.

B. Class Hierarchy

Vehicle
Vehicle is an abstract superclass that contains
common vehicle information such as brand and year.

It defines two abstract methods:
startEngine()
stopEngine()

It also contains a concrete method displayInfo().

Car
Car extends Vehicle and contains additional fields:
doors
fuelType

It overrides startEngine() and stopEngine().

Motorcycle
Motorcycle extends Vehicle and contains:
hasSidecar

It overrides startEngine() and stopEngine().

Truck
Truck extends Vehicle and contains:
capacity
numAxles

It overrides startEngine() and stopEngine().

Driver
Driver stores the driver's name and license number.
Vehicles store a reference to a Driver object.

The same Driver can be assigned to multiple vehicles,
demonstrating aggregation.

Access Modifiers

private protects fields from direct access outside 
their own class.
protected allows subclasses to access the year field.
default (package-private) allows classes in the same
package to access getBrand().
public allows methods to be accessed from other classes.

Method Overriding

Each subclass provides its own implementation of
startEngine() and stopEngine().

This allows each vehicle type to have different
engine behavior.

C. Instructions to Compile and Run

Open the project directory in a terminal.

Compile the Java files:

    javac -d out src/*.java

Run the application:

    java -cp out Main

Alternatively, run Main.java directly using IntelliJ IDEA.

D. Screenshots

Add screenshots of the program output here.

![img.png](img.png)

E. Reflection

Inheritance simplified the project because common
vehicle properties and methods were defined once in
the Vehicle superclass. Car, Motorcycle, and Truck
could reuse this functionality while adding their own
specific fields and behaviors.

Method overriding allowed each vehicle to implement
its own engine starting and stopping behavior. Using
protected and default access modifiers helped me
understand how access permissions work between
classes in the same package and subclasses. One
challenge was understanding the difference between
private, protected, and package-private access.

