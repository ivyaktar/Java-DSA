package com.kunal.staticExample;

import java.util.Arrays;

public class InnerClasses {// the most outside classes which not under any other classes can not be static.
/*only inner classes will be static. as static stuff is not dependent on the object of its class we can use the static class to create a new obj. 
if it was not static there needs to be a object of the owner class to use the innerclass. kono kisu use korte hole oitar owner class er obj lage jodi obj badei use korte chai taile static lagbe.  */
    static class Test {
        String name;
        public Test(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    public static void main(String[] args) {
        Test a = new Test("Kunal");
        Test b = new Test("Rahul"); // these two obj have different indentities as its the obj of a class which can have its own instances internally.static just means it is not dpendenat on the obj of the owner class it has its own identity and it can do anything independently.
// static stuff resolves during compile time.
        System.out.println(a);

//        System.out.println(a.name);
//        System.out.println(b.name);
    }
}

//static class A {
//
//}