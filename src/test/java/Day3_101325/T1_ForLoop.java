package Day3_101325;

import java.util.ArrayList;
import java.util.Arrays;

public class T1_ForLoop {


    public static void main(String[] args) {
        //crate Array list of cities
        ArrayList<String> cities = new ArrayList<>();

        cities.add("Brooklyn");
        cities.add("Queens");
        cities.add("Bronx");
        cities.add("Manhattan");
        cities.add("Staten Island");

        //iterate through the entire list of cities and print out each one

        for (int i=0; i < cities.size(); i++){

            System.out.println("City is " + cities.get(i));

        } //end of loop

    }//end of main

} //end of class