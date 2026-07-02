import java.util.Random;
import java.util.Scanner; 

public class HeadsorTails {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Random random = new Random();

        int heads = 0;
        int tails = 0;

        System.out.println("Who are you?");

        String name = sc.nextLine();

        System.out.println("Hello, " + name + "!");

        System.out.println("Tossing a coin...");

        for(int i=1;i<=3;i++){

            boolean result = random.nextBoolean();

            if(result){

                System.out.println("Round "
                        + i
                        + ": Heads");

                heads++;

            }
            else{

                System.out.println("Round "
                        + i
                        + ": Tails");

                tails++;

            }

        }

        if(heads > tails){

        System.out.println(
            name
            + " won!");

    }
        else{

        System.out.println(
            name
            + " lost!");

    }

        System.out.println(
                "Heads: "
                + heads
                + ", Tails: "
                + tails);

        sc.close();

    }

}