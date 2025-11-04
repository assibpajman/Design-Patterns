package controller;

import model.*;

/**
 * @author Assib Pajman
 *
 */
public class FactoryMethodLauncher {

    public static void main(String[] args) {
//        zonder factory method
        BakProduct bakProduct1 = new Gebak();
        BakProduct bakProduct2 = new Gebak();
        BakProduct bakProduct3 = new Gebak();

//        met factory method
        Oven oven = new GebakOven();
        BakProduct bakProduct4 = oven.factoryMethod();
        BakProduct bakProduct5 = oven.factoryMethod();
        BakProduct bakProduct6 = oven.factoryMethod();

        System.out.println(bakProduct6);
    }
}
