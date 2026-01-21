import java.util.Scanner;

public class tictac{

    static char[][] b = new char[3][3];
    static char p = 'X';

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean again;

        do {
            init();
            while (true) {
                print();
                System.out.println("Player " + p + " enter row and column:");
                int r = sc.nextInt(), c = sc.nextInt();

                if (valid(r, c)) {
                    b[r][c] = p;
                    if (win()) {
                        print();
                        System.out.println("Player " + p + " wins!");
                        break;
                    }
                    if (full()) {
                        print();
                        System.out.println("It's a draw!");
                        break;
                    }
                    p = (p == 'X') ? 'O' : 'X';
                } else {
                    System.out.println("Invalid move");
                }
            }
            System.out.println("Play again? (yes/no)");
            again = sc.next().equalsIgnoreCase("yes");
        } while (again);

        sc.close();
    }

    static void init() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                b[i][j] = ' ';
        p = 'X';
    }

    static boolean valid(int r, int c) {
        return r >= 0 && r < 3 && c >= 0 && c < 3 && b[r][c] == ' ';
    }

    static boolean win() {
        for (int i = 0; i < 3; i++)
            if ((b[i][0] == p && b[i][1] == p && b[i][2] == p) ||
                (b[0][i] == p && b[1][i] == p && b[2][i] == p))
                return true;

        return (b[0][0] == p && b[1][1] == p && b[2][2] == p) ||
               (b[0][2] == p && b[1][1] == p && b[2][0] == p);
    }

    static boolean full() {
        for (char[] r : b)
            for (char c : r)
                if (c == ' ') return false;
        return true;
    }

    static void print() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + b[i][0] + " | " + b[i][1] + " | " + b[i][2]);
            if (i < 2) System.out.println("---+---+---");
        }
    }
}