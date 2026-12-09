public class Week9LabRaymond{
    private int constant = 2;
    private int[] twos;
    public Week9LabRaymond() {
        twos = new int[50];
        for (int i = 0; i < 50; i++){
            twos[i] = i * constant + 2;
        }
    }

    

    public static void main(String[] args){
        Week9LabRaymond runner = new Week9LabRaymond();
        for (int i = 0; i < 50; i++){
            System.out.println(runner.twos[i]);
        }
    }
}