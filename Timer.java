import java.util.Scanner;

public class Timer {
    public static void main(String[] args) throws InterruptedException {
        Scanner in = new Scanner(System.in);
        int i = in.nextInt();   //  input for the duration of the timer
        in.close();

        while (i>0) {
            System.out.print(i+" ");
            Thread.sleep(1000); //  to halt for 1 second each time
            i--;
        }
    }
}