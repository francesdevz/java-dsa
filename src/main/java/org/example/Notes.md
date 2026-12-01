OOP: The Four Pillars

Object Oriented Programming models a system that combines the data and behavior that change the data, it rests in four pillars so first is encapsulation, to protect the object internal state and control how other objects interact with it,
abstraction expose only the essential functionality or contract, it hides the implementation details. inheritance, it reuses or inherit the existing class and inherit the attributes and behaviors, lastly is the polymorphism same method but can apply different behaviors depending on the actual object implementation

Classes, Objects and Constructors

A class is a blueprint that defines the attributes, and methods of the objects. Objects is an instance of the class, objects has its own copy of instance fields. constructors initializes a new object, it has same class name and no return type. if i add none, the compiler will automatically add and if i write my own constructor the default will removed. i use multiple constructors within the class so its called constructor overloading, and i use the this() to chain with the constructor matching parameter list.


Access Modifiers, static and final

java has four level of access, first is public it is accessible to any package, protected is accessible same package and subclasses, package-private or no modifiers is accessible only to same package and lastly is the private, it is accessible only in the same class. my default restrictive level that works is private for fields and public only for API i actually want others to use. final means by different context, final can only assigned once, final methods cannot overridden and final class cant be extended, and final reference cant point to other objects reference, static belongs to the class itself and static method cant be overridden and only hidden

Overloading vs Overriding

Overloading is multiple methods with same name but different parameter list, compiler picks one at compiler time from arguments type, so it cant distinguish the overload based on the return type only, Overriding is a subclass replacing the parent method with same signature and we can apply different behaviors of it. the JVM picks the version at runtime from the actual object type which is dynamic dispatch


Abstract Class vs Interface

both define a contract, the difference is what they are for. for an interface describes capability: what a type can do, so a class can implement many interfaces, and interfaces have no instance state like fields, constructors, an abstract class can have partial implementation, can only extend one class, this is used  if the class is closely related to the abstract class, we can use instances fields, constructors, methods


==, equals() and hashCode()

== compares primitives by value and objects by identity, meaning whether they're the same object. equals() compares logical equality, but Object's default is identity, so value classes override it. If I override equals(), I override hashCode() too, because equal objects must have equal hash codes. Otherwise a HashMap or HashSet looks in the wrong bucket and can't find an object that's logically there. I base both on the same immutable fields, or just use a record.


Strings, the String Pool and StringBuilder

String is an immutable, like sample we use the toUpperCase() function or concat, it does not modify the original value instead it creates a new object and adds it in the memory heap and the previous is considered as garbage collection.
String literals is stored in the string pool, so for example the "hello" text is written twice both objects points to same objects in the memory heap. if we use the new String() it creates a new object in the heap so it does not equals anymore because if we use the double equals sign for a wrapper class it only based on the objects identity, so we should used the equals() because it is based on the value of the objects, StringBuilder as more faster and mutable, everytime we iterate a string and append, it does not creates new object but instead it modify the original value


Immutable Classes

Immutable classes are a class whose state cannot modifiable after the construction, so we can achieve this by making a final fields and no setters only and making constructor initializes only the fields or use record for immutable objects and add a compact constructor to validate before the object is created

