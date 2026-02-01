public class Student {//template blueprint class design kora lagbe variable e jaiga rakha lagbe to store different students info
    public String name;// instance variable or object dependent variable
    public String id;

    //access_modifier void/return_type method (parameters)
    public void showDetail(){// instance method ba object dependent method
        System.out.println(name+" "+id);
        System.out.println(name+" is now standing");

    }

}
