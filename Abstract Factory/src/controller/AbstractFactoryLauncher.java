package controller;

import model.*;

/**
 * @author Assib Pajman
 *
 */
public class AbstractFactoryLauncher {

    public static void main(String[] args) {
//        zonder abstract factory
        BakProduct bakProduct1 = new Croissant();
        BakProduct bakProduct2 = new Quiche();


//        met abstract factory
        OvenFactory ovenFactory = new FranseOvenFactory();
        BakProduct bakProduct3 = ovenFactory.maakZoet();
        BakProduct bakProduct4 = ovenFactory.maakHartig();

        System.out.println(bakProduct3);
        System.out.println(bakProduct4);
    }
}
