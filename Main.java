import java.util.Scanner;
import java.util.Random;
public class Main {

// java dice program


    public static void main(String[] args){

  Scanner scanner = new Scanner(System.in);
  Random random  = new Random();

  int numOfDice;
  int total = 0;

  System.out.print("enter the # of dice to roll: ");
  numOfDice = scanner.nextInt();

  if(numOfDice>0){

      for(int i = 0; i < numOfDice; i++){

          int roll = random.nextInt(1, 7);
          printDie(roll);
          System.out.println("you rolled: " + roll);

          total = total + roll;
      }

      System.out.println("total: " + total);
  }

  else{

      System.out.println("# of dice must be greater than 0");
  }
scanner.close();


    }

    static void printDie(int roll){

        String dice1 = ""
    }
}
