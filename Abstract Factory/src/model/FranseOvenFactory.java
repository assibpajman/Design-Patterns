package model;

/**
 * @author Assib Pajman
 *
 */
public class FranseOvenFactory implements OvenFactory {
    @Override
    public BakProduct maakZoet() {
        return new Croissant();
    }

    @Override
    public BakProduct maakHartig() {
        return new Quiche();
    }
}
