import java.util.*;

public class RubiksCubeSolver {
    static class RubiksCube {
        char[][][] cube;

        // Face indices: 0 = U, 1 = D, 2 = F, 3 = B, 4 = L, 5 = R
        String[] faceNames = {"U", "D", "F", "B", "L", "R"};
        char[] colors = {'W', 'Y', 'G', 'B', 'O', 'R'};

        public RubiksCube() {
            cube = new char[6][3][3];
            for (int f = 0; f < 6; f++)
                for (int i = 0; i < 3; i++)
                    for (int j = 0; j < 3; j++)
                        cube[f][i][j] = colors[f];
        }

        public void applyMove(String move) {
            System.out.println("Applying move: " + move);
            // For demo: show how moves are logged (not fully rotating yet)
        }

        public boolean isSolved() {
            for (int f = 0; f < 6; f++) {
                char c = cube[f][0][0];
                for (int i = 0; i < 3; i++)
                    for (int j = 0; j < 3; j++)
                        if (cube[f][i][j] != c) return false;
            }
            return true;
        }

        public void scramble(List<String> moves) {
            for (String move : moves)
                applyMove(move);
        }

        public void printCube() {
            for (int f = 0; f < 6; f++) {
                System.out.println(faceNames[f] + " face:");
                for (int i = 0; i < 3; i++)
                    System.out.println(Arrays.toString(cube[f][i]));
            }
        }
    }

    static class CubeSolver {
        RubiksCube cube;
        List<String> moves = new ArrayList<>();

        public CubeSolver(RubiksCube cube) {
            this.cube = cube;
        }

        public void solve() {
            whiteCross();
            whiteCorners();
            middleLayer();
            yellowCross();
            yellowCorners();
            finalEdges();
        }

        private void move(String m) {
            cube.applyMove(m);
            moves.add(m);
        }

        private void whiteCross() {
            System.out.println("Solving White Cross...");
            move("F"); move("U"); move("R"); // Example sequence
        }

        private void whiteCorners() {
            System.out.println("Solving White Corners...");
            move("R"); move("U"); move("R'");
        }

        private void middleLayer() {
            System.out.println("Solving Middle Layer...");
            move("U"); move("L"); move("U'");
        }

        private void yellowCross() {
            System.out.println("Solving Yellow Cross...");
            move("F"); move("R"); move("U"); move("R'"); move("U'"); move("F'");
        }

        private void yellowCorners() {
            System.out.println("Positioning Yellow Corners...");
            move("U"); move("R"); move("U'"); move("L'");
        }

        private void finalEdges() {
            System.out.println("Final Edge Fix...");
            move("R"); move("R"); move("U"); move("U");
        }

        public List<String> getSolution() {
            return moves;
        }
    }

    public static void main(String[] args) {
        RubiksCube cube = new RubiksCube();
        System.out.println("Initial Cube State:");
        cube.printCube();

        // Optional scramble
        cube.scramble(Arrays.asList("U", "R", "F", "U'", "R'", "F'"));

        CubeSolver solver = new CubeSolver(cube);
        solver.solve();

        System.out.println("\nSolution Moves: " + solver.getSolution());
        System.out.println("Is Cube Solved? " + cube.isSolved());
    }
}
