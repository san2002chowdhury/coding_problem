import java.util.*;

public class Pattern1 {
    public static void main(String args[]) {
        for (int line = 1; line <= 4; line++)//that run in outer loop
         {
            for (int star = 1; star <= line; star++)//that run in inner loop means "stars" 
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
