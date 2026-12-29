import java.util.Random;

public class Grid {

    static Random rand = new Random();

    public static void generateGrid(){

        int min = 1;
        int max = 9;

        int gridSize = rand.nextInt((max - min) + 1) + min;

        max = gridSize-1;

        int [][] grid = new int[gridSize][gridSize];

        for(int i = 0; i < gridSize; i++){
            for(int j = 0; j < gridSize; j++ ){

                grid[i][j] = rand.nextInt((max - min) + 1) + min;
            }
        }

        for(int [] nums : grid){
            for(int num : nums){

                System.out.print(num +" ");
            }
            System.out.println();
        }
    }


    static void main() {

        generateGrid();
    }
}
