package OOPs;

public class Main {
    public static void main(String[] args) {
        //store 5 roll nos
        int[] numbers = new int[5];

        //store 5 names
        String[] names = new String[5];

        //data of 5 students {roll no, name, marks}
        int[] rno = new int[5];
        String[] name = new String[5];
        float[] marks = new float[5];

        Student[] student = new Student[5];

        //what does "new" does
        // ->dynamic memory allocation

        //declaring
        /*Student kunal;
        kunal = new Student();*/

        Student kunal = new Student();

        // Student() -> this is a constructor
        /*for understanding we can say that a constructor is
        like a object variables assigning but without repetition
        as like we are doing in this case below like for two students we
        have to assign value of rno separately using kunal.rno or rahul.rno
        */
        /* a constructor basically defines what
        * happens when your object will be created*/

        kunal.rno = 13;
        kunal.name = "Kunal Kushwaha";
        // kunal.marks = 88.5f;

        //System.out.println(kunal);
        System.out.println(kunal.rno);
        System.out.println(kunal.name);
        System.out.println(kunal.marks);
    }
}

//create a class
//for every single student
class Student {
    int rno;
    String name;
    float marks = 90;
}

//Definitions
/*
a class is an template of an object.
an object is an instance of an class.
            class -> CAR (set of rules/template/ OR a new datatype defined)
     |            |            |
     |            |            |
    BMW M4   MERC_g_class    Pagani    -> objects of a class

    Class - logical construct
    Object - Physical reality

instance variable:  variables inside the
objects are known as instance variables
*/