package Day5_102025;

public class T4_Loop_Array_Conditions {
    public static void main(String[] args) {
        //create a linear array of fruits
        String[] fruits = new String[]{"Apple", "Banana", "Orange", "Grape"};


        //loop through entire Linear array but print only when fruit is Mango or Orange
        for (int i = 0; i < fruits.length; i++) {

            if (fruits[i] == "Grape") {
                System.out.println("The fruit is " + fruits[i]);
            } else if(fruits[i] == "Orange"){
                    System.out.println("The fruit is " + fruits[i]);
                }//end of else if
            }//end of loop
            }//end of main
        }//end of class

