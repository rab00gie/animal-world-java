public class World {

    int width = 10;
    int height = 10;
    String empty = ".";

    String[][] grid = new String[height][width];

    public World() {
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                grid[row][col] = empty;
            }
        }
    }

    public String getCell(int row, int col) {
        if (row >= 0 && row < height &&
            col >= 0 && col < width) {
            return grid[row][col];
        } else {
            return "Outside";
        }
    }

    public void printWorld() {
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                System.out.print(grid[row][col] + " ");
            }
            System.out.println();
        }
    }
}
