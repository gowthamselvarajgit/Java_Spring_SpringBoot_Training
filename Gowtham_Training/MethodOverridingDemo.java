class Animal{
    public void sound(){
        System.out.println("Animal Gives Sound");
    }
}

class Dog extends Animal{
    public void sound(){
        System.out.println("Dog Barks");
    }
}

class Cat extends Animal{
    public void sound(){
        System.out.println("Cat Meow");
    }
}

class Cow extends Animal{
    public void sound(){
        System.out.println("Cow Moow");
    }
}

public class MethodOverridingDemo{
    public static void main(String[] args) {

        Animal dog = new Dog();
        dog.sound();
        Animal cat = new Cat();
        cat.sound();
        Animal cow = new Cow();
        cow.sound();
    }
}