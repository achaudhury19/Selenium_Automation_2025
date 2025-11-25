package Day2_100725;

import java.util.ArrayList;

public class T3_ArrayList {

    public static void main(String[] args) {
    //create countries Array list
        ArrayList <String> countries = new ArrayList<>();

countries.add("USA");
countries.add("China");
countries.add("Bangladesh");
countries.add("Canada");

            //print out first and third  values from countries list

        System.out.println("the First value is " + countries.get(0) + " and the third value is " + countries.get(2));

        countries.add("Japan");

        System.out.println("The new country is " + countries.get(4));

    } //end of main


}// end of class
