/**
 * Provides methods to print a number of stars.
 */
public class PrintStars {

    /**
     * Prints 5 stars
     */
    public void print5Stars() {
        for (int i = 0; i < 5;i++) { //needed to update i so it would run correctly
            System.out.print("*");
        }
        System.out.println();
    }

    public void printStars(int stars){ //printStars method

        for (int i = 0; i < stars; i++){ //for every value that is available print a star
            System.out.print("*");
        }
        System.out.println(); //print out all the stars
    }


    public static void main(String[] args) {
        PrintStars runner = new PrintStars();
        runner.print5Stars();
        int starNum1 = 12; //input variable for new method
        int starNum2 = -3; 
        PrintStars newConstellation1 = new PrintStars(); //new objects
        PrintStars newConstellation2 = new PrintStars();
        newConstellation1.printStars(starNum1); //prints 12 stars
        newConstellation2.printStars(starNum2); //prints no stars, neg. num.
    }
}
