package model;

/**
 * @author Assib Pajman
 *
 */
public class GebakOven extends Oven {
    @Override
    public BakProduct factoryMethod() {
        return new Gebak();
    }
}
