import java.util.Scanner;

public class GuesserGameProject {
    static class Guesser {
        int guessernumber;

        public int takenumberguesser() {
            Scanner sc = new Scanner(System.in);
            System.out.println("Guesser Guess a number");
            guessernumber = sc.nextInt();
            return guessernumber;
        }
    }

    static class player {
        public int takeplayernumber() {
            Scanner sc = new Scanner(System.in);
            System.out.println("Player Guess a number");
            int playernumber = sc.nextInt();
            return playernumber;
        }
    }

    static class umpire {
        int guesser;
        int player1;
        int player2;
        int player3;

        public void collectfromguesser() {
            Guesser g = new Guesser();
            guesser = g.takenumberguesser();
        }

        void collectfromplayer() {
            player p1 = new player();
            player1 = p1.takeplayernumber();

            player p2 = new player();
            player2 = p2.takeplayernumber();

            player p3 = new player();
            player3 = p3.takeplayernumber();
        }

        public void compare() {
            if (player1 == guesser) {
                if (player2 == guesser && player3 == guesser) {
                    System.out.println("All Player won the Game");
                } else if (player2 == guesser) {
                    System.out.println("player1 and player2 won the Game");
                } else if (player3 == guesser) {
                    System.out.println("Player1 and player3 won the game");
                } else {
                    System.out.println("Player1 only won the Game");
                }
            } else if (player2 == guesser) {
                if (player3 == guesser) {
                    System.out.println("Player2 and player3 won the Game ");
                } else {
                    System.out.println("Player2 only won the Game");
                }
            } else if (player3 == guesser) {
                System.out.println("player3 only won the Game");
            } else {
                System.out.println("No one won the Game");
            }
        }
    }

    public static void main(String[] args) {
        umpire u = new umpire();
        u.collectfromguesser();
        u.collectfromplayer();
        u.compare();
    }

}
