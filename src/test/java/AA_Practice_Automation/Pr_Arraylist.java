package AA_Practice_Automation;

import java.util.ArrayList;

public class Pr_Arraylist {

    static void main() {
        //create Array list of states
        ArrayList<String> states = new ArrayList<>();
        //Add states
        states.add("Cali");
        states.add("NY");
        states.add("NJ");
        //print out the second state
        System.out.println("The second states is " + states.get(1));

    }//end of main
}//end of class


