package Day2_100725;

import java.util.ArrayList;

public class T4_ArrayList_Integer {

    public static void main(String[] args) {

//declare the integer area code arraylist

        ArrayList <Integer> areacode = new ArrayList<>();

        areacode.add(212);
        areacode.add(345);
        areacode.add(845);
        areacode.add(999);


        //print first and last area code form the Integer Arraylist

        System.out.println("the first area code is " + areacode.get(0) + " The last area code is " + areacode.get(3));

    } //end of main


} //end of class
