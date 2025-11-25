package Action_Items;

import java.util.ArrayList;

public class ActionItem_1_A1 {
    public static void main(String[] args) {


        ArrayList <String> regions = new ArrayList<>();

        regions.add("Midwest");
            regions.add("Northeast");
            regions.add("Pacific");

        System.out.println("The first region is " + regions.get(0) + " and the last region is " + regions.get(2));

        ArrayList <Integer>  areacode = new ArrayList<>();

            areacode.add(202);
            areacode.add(845);
            areacode.add(318);

        System.out.println("The second value is " + areacode.get(1) + " and the third value is " + areacode.get(2));

        System.out.println("The size of the region is " + regions.size());

    }//end of main
} //end of class
