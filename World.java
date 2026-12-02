public class World {

    String[][] grid = new String[10][10];

    public World() {

        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                grid[row][col] = ".";
            }
        }
    }
}
