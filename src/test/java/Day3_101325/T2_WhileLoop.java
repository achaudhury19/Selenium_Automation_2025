package Day3_101325;


public class T2_WhileLoop {

        public static void main(String[] args) {

            // Create linear array of countries
            String[] countries = new String[] {"USA", "Japan", "Bangladesh", "Turkey", "Canada"};

            // Loop through entire array and print each value using while
            int i = 0; //your starting point comes first
            while (i < countries.length) {
                System.out.println("The Country is " + countries[i]);
                i++;
    } //end of while loop

        } //end of main
    } //end of class