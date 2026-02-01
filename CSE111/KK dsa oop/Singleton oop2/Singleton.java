package com.kunal.singleton;// oop 2 1:10:00 mins

import com.kunal.access.A;

public class Singleton {
    private Singleton () {//private constructor. I don't want to create a second obj of this class. only one obj hobe

    }

    private static Singleton instance;

    public static Singleton getInstance() {
        // check whether 1 obj only is created or not
        if (instance == null) {
            instance = new Singleton();
        }

        return instance;
    }

}
