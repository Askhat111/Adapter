public class Dog implements Animal {
    @Override
    public void makeSound()
    {
        System.out.println("Dog barks:Gaf,Gaf.");
    }
    @Override
    public void move()
    {
        System.out.println("Dog runs.");
    }
}
