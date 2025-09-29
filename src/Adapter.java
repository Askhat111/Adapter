public class Adapter implements Animal {
    private Object adaptee;

    public Adapter(Object adaptee) {
        this.adaptee = adaptee;
    }
    @Override
    public void makeSound() {
        if (adaptee instanceof Cat) {
            ((Cat) adaptee).meow();
        } else if (adaptee instanceof Bird) {
            ((Bird) adaptee).tweet();
        } else {
            System.out.println("Unknown sound.");
        }
    }
    @Override
    public void move() {
        if (adaptee instanceof Cat) {
            ((Cat) adaptee).walk();
        } else if (adaptee instanceof Bird) {
            ((Bird) adaptee).fly();
        } else {
            System.out.println("Unknown movement.");
        }
    }
}
