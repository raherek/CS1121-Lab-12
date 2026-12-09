import java.util.Arrays;
public class Week9Lab {
    private int[] array = new int[50]; //private variable to be used the class creating an empty array with 50 spaces

    public Week9Lab() {
        for (int i = 0; i < array.length; i++) {
            array[i] = (2*(i+1)); //initializes the array to be multiples of two
        }
    }
    public static void main(String[] args) {
        Week9Lab test = new Week9Lab(); //creates object
        System.out.println(Arrays.toString(test.array)); //prints array
    }
}
