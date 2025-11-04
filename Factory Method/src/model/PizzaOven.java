package model;

/**
 * @author Assib Pajman
 *
 */
public class PizzaOven extends Oven {
    @Override
    public BakProduct factoryMethod() {
        return new Pizza();
    }
}
