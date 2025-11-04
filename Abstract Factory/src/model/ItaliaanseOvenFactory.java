package model;

/**
 * @author Assib Pajman
 *
 */
public class ItaliaanseOvenFactory implements OvenFactory {
    @Override
    public BakProduct maakZoet() {
        return new Tiramisu();
    }

    @Override
    public BakProduct maakHartig() {
        return new Pizza();
    }
}
