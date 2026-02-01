package com.kunal.properties.inheritance;

import java.util.ArrayList;

public class BoxWeight extends Box{
    double weight;

    public BoxWeight() {//step 1: normal cons
        this.weight = -1; // child cons e kono parameter na thakle o tokhon parent er same looking cons without any parameter oita invisible e call korbe
    }

//    @Override
    static void greeting() {
        System.out.println("Hey, I am in BoxWeight class. Greetings!");
        ArrayList list = new ArrayList();
    }

    BoxWeight (BoxWeight other) {// child cons e kono parameter thaklei o oi parameter diye super er const call korbe;
        super(other);
        weight = other.weight;
    }

    BoxWeight(double side, double weight) {
        super(side);
        this.weight = weight;
    }

    public BoxWeight(double l, double h, double w, double weight) {
        // used to initialise  values present in parent class //finding the closest similar looking super cons then set the rest as normal initiliazation
        super(l, h, w);//here we can pass private l value.
        // what is this? call the parent class constructor to set this obj value
//        System.out.println(super.weight);
        this.weight = weight;
    }

}
