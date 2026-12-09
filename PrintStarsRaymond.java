/**
 * Provides methods to print a number of stars.
 */
public class PrintStarsRaymond {

    /**
     * Prints 5 stars
     */
    public void print5Stars() {
        for (int i = 0; i < 5; i++) {
            System.out.print("*");
        }
        System.out.println();
    }

    /**
     * 
     * Inputs value, prints an amount of stars (*)
     * equal to the input value
     * 
     * 
     * @param value is the number of stars that you want to print
     */
    
    public void printStars(int value) {
        if (value > 0){
            for (int f = 0; f < value; f++) {
                System.out.print("*");
            }
            System.out.println();
        }
        else {
            throw new RuntimeException("Please input a non-negative value");
        }
    
    }


    public static void main(String[] args) {
        PrintStarsRaymond runner = new PrintStarsRaymond();
        runner.print5Stars();
        runner.printStars(10);
    }
}
