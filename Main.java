import java.util.Scanner;
import java.util.Random;
public class Main {

    public static void main(String[] args) {
        char[][] board = {
        {' ', ' ', ' '},
         {' ', ' ', ' '},
         {' ', ' ', ' '}};
         printbord(board);
        Scanner input = new Scanner(System.in);

        while (true) {

            System.out.println("Enter your move (1-9) ");
            String move = input.nextLine();

            while (!isvalid(board, move)) {// طول ما اختياره لمكان محجوز اطبع الرساله ويختار مكان ثاني
                System.out.println("already taken");
                move = input.nextLine();
            }

            playermove(board,move,'X');
            printbord(board);

            if (iswinner(board, 'X')) {
                System.out.println("Congratulations you win");
                break;
            }

            Random rand = new Random();
            int ComputerNum = rand.nextInt(9) + 1;
            String ComputerMove = String.valueOf(ComputerNum);// حولت الراندوم من رقم لنص

            while (!isvalid(board, ComputerMove)) {// عشان مايختار مكان محجوز من المستخدم
                ComputerNum = rand.nextInt(9) + 1;
                ComputerMove = String.valueOf(ComputerNum);
            }

            System.out.println("Computer chose  " + ComputerMove);
            playermove(board, ComputerMove, 'O');// يبدا الكمبيوتر يكتب 0
              printbord(board);// ابديت للوحه العب

            if (iswinner(board, 'O')) {
                System.out.println("Computer win");
                break;
            }
        }
    }
    public static void printbord(char[][] board) {
       System.out.println(board[0][0] + " | " + board[0][1] + " | " + board[0][2]);
         System.out.println("- + - + -");
        System.out.println(board[1][0] + " | " + board[1][1] + " | " + board[1][2]);
         System.out.println("- + - + -");
         System.out.println(board[2][0] + " | " + board[2][1] + " | " + board[2][2]);
    }



    public static boolean isvalid(char[][] board, String move) {
        switch (move) {
            case "1": return (board[0][0] == ' '); // return بدل الbreak ، boolean عشان الكلاس عندي
             case "2": return (board[0][1] == ' ');
             case "3": return (board[0][2] == ' ');
             case "4": return (board[1][0] == ' ');
             case "5": return (board[1][1] == ' ');
             case "6": return (board[1][2] == ' ');
            case "7": return (board[2][0] == ' ');
            case "8": return (board[2][1] == ' ');
            case "9": return (board[2][2] == ' ');
            default: return false;
        }
    }

    public static void playermove(char[][] board, String move, char symbol) {
        switch (move) {
             case "1": board[0][0] = symbol;break;
             case "2": board[0][1] = symbol; break;
            case "3": board[0][2] = symbol ;break;
             case "4": board[1][0] = symbol;break;
             case "5": board[1][1] = symbol ;  break;
            case "6": board[1][2] = symbol; break;
             case "7": board[2][0] = symbol;  break;
             case "8": board[2][1] = symbol; break;
             case "9": board[2][2] = symbol;  break;
        }
    }


    public static boolean iswinner(char[][] b, char s) {
        return (b[0][0] == s && b[0][1] == s && b[0][2] == s) ||// فوز الصف الاول
                 (b[1][0] == s && b[1][1] == s && b[1][2] == s) ||// الصف الثاني
                (b[2][0] == s && b[2][1] == s && b[2][2] == s) ||// فوز الصف الثالث
                 (b[0][0] == s && b[1][0] == s && b[2][0] == s) ||//العامود الاول
                 (b[0][1] == s && b[1][1] == s && b[2][1] == s) ||// العامود الثاني
                 (b[0][2] == s && b[1][2] == s && b[2][2] == s) ||//العامود الثالث
               (b[0][0] == s && b[1][1] == s && b[2][2] == s) ||// فوق من اليسار لليمين
                (b[0][2] == s && b[1][1] == s && b[2][0] == s);// من يمين لليسار
    }
}

// Final update for logic
