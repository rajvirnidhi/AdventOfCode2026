import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

class Day3 {
    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(Path.of("input.txt"));

        char[][] grid = new char[lines.size()][];

        for (int i = 0; i < lines.size(); i++) {
            grid[i] = lines.get(i).toCharArray();
        }

        int squareCount = 0;

        int s = 0;
        for(int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == '#') {
                    int k = j + 1;
                    while(k < grid[i].length) {
                        if (grid[i][k] == '#') {
                            s = k - j;
                            if (s > 0) {
                                if (i + s < grid.length && grid[i + s][j] == '#' && grid[i + s][j + s] == '#') {
                                    squareCount++;
                                }
                            }
                        }
                        k++;
                    }
                }            
            }
        }
        System.out.println(squareCount);
    }
}