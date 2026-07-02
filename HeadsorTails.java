import java.util.Random;

public class HeadsorTails {

    public static void main(String[] args) {

        Random random = new Random();

        int heads = 0;
        int tails = 0;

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
            "You won!");

    }
        else{

            System.out.println(
            "You lost!");

    }

        System.out.println(
                "Heads: "
                + heads
                + ", Tails: "
                + tails);

    }

}