import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Random casuale = new Random();
    int segreto = casuale.nextInt(100)+1;
    Scanner tastiera = new Scanner(System.in);
    int tentativo = 0;
    int mosse = 0;
    System.out.println("Indovina il numero tra 1 e 100");

    while(tentativo != segreto) {
      tentativo = tastiera.nextInt();
      mosse++;
      if(tentativo<segreto)
      System.out.println("Più alto");

      if(tentativo>segreto)
      System.out.println("Più basso");
    }
    System.out.println("Hai indovinato in "+ mosse + " mosse");
    }

}
