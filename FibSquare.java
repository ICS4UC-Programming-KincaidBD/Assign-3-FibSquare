import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Reads coordinate test files and finds the Fibonacci
 * square number for each (x, y) pair.
 * @author KincaidBD
 * @version 1.0
 * @since 2026-12-16
 */
class FibSquare {

    /**
     * Returns the 1-based index of the Fibonacci square containing (x, y).
     *
     * @param x the x-coordinate
     * @param y the y-coordinate
     * @return the Fibonacci square number containing (x, y)
     */
    public static int FibSquared(final int x, final int y) {
        // Start at square F(1) with side length 1 and top-left corner at 
        // (0, 0).
        return findSquareRecursive(x, y, 1, 0, 1, 0, 1, -1, 0);
    }

    /**
     * Recursively expands the Fibonacci bounding box until (x, y) falls inside it.
     *
     * @param x         the x-coordinate
     * @param y         the y-coordinate
     * @param squareNum the current Fibonacci square index
     * @param prevFib   the previous Fibonacci number
     * @param currFib   the current Fibonacci number
     * @param left      left x-boundary of the current rectangle
     * @param right     right x-boundary of the current rectangle
     * @param bottom    bottom y-boundary of the current rectangle
     * @param top       top y-boundary of the current rectangle
     * @return the Fibonacci square number containing (x, y)
     */
    private static int findSquareRecursive(
            int x,
            int y,
            int squareNum,
            long prevFib,
            long currFib,
            long left,
            long right,
            long bottom,
            long top) {
        // Base case: stop recursing once (x, y) is inside the current rectangle.
        if (x >= left && x <= right && y >= bottom && y <= top) {
            return squareNum;
        }

        int nextSquareNum = squareNum + 1;
        long nextPrevFib = (nextSquareNum == 2) ? 1 : currFib;
        long nextCurrFib = (nextSquareNum == 2) ? 1 : (prevFib + currFib);

        long nextLeft = left;
        long nextRight = right;
        long nextBottom = bottom;
        long nextTop = top;

        // Expand clockwise after F(1): left, up, right, down.
        int direction = nextSquareNum % 4;
        if (direction == 2) {
            nextLeft -= nextCurrFib;
        } else if (direction == 3) {
            nextTop += nextCurrFib;
        } else if (direction == 0) {
            nextRight += nextCurrFib;
        } else {
            nextBottom -= nextCurrFib;
        }

        return findSquareRecursive(
                x,
                y,
                nextSquareNum,
                nextPrevFib,
                nextCurrFib,
                nextLeft,
                nextRight,
                nextBottom,
                nextTop);
    }

    /**
     * Processes all (x, y) integer pairs inside a single input file.
     *
     * @param fileName path to the input text file
     */
    private static void processFile(String fileName) {
        File file = new File(fileName);
        System.out.println("= " + fileName + " =");

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextInt()) {
                int x = scanner.nextInt();
                if (!scanner.hasNextInt()) {
                    break;
                }
                int y = scanner.nextInt();
                System.out.println(FibSquared(x, y));
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        }
    }

    /**
     * Runs FibSquare on each input file in sequence.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        String[] inputFiles = {
            "FibSquareInput1.txt",
            "FibSquareInput2.txt",
            "FibSquareInput3.txt"
        };

        for (String fileName : inputFiles) {
            processFile(fileName);
        }
    }
}
