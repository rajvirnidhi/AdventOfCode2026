import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

class Day3_1 {
    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(Path.of("input.txt"));

        char[][] grid = new char[lines.size()][];
        for (int i = 0; i < lines.size(); i++) {
            grid[i] = lines.get(i).toCharArray();
        }

        long squareCount = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] != '#') {
                    continue;
                }

                for (int k = 0; k < grid.length; k++) {
                    for (int l = 0; l < grid[k].length; l++) {
                        if (grid[k][l] != '#' || (i == k && j == l)) {
                            continue;
                        }

                        int dr = k - i;
                        int dc = l - j;

                        int rowC = i + dc;
                        int colC = j - dr;
                        int rowD = k + dc;
                        int colD = l - dr;

                        if (rowC >= 0 && rowC < grid.length &&
                            rowD >= 0 && rowD < grid.length &&
                            colC >= 0 && colC < grid[rowC].length &&
                            colD >= 0 && colD < grid[rowD].length &&
                            grid[rowC][colC] == '#' &&
                            grid[rowD][colD] == '#') {
                            squareCount++;
                        }
                    }
                }
            }
        }

        System.out.println(squareCount / 4);
    }
}