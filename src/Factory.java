public class Factory {

    public static Animal adapt(Object adaptee)
    {
        if (adaptee instanceof Cat || adaptee instanceof Bird)
        {
            return new Adapter(adaptee);
        }
        throw new IllegalArgumentException("Unknown adaptee");
    }
}
