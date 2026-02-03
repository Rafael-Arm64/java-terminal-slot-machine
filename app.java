import java.util.*;
public class app {
    public static void main(String[] args){
       int choice;
       int slot1;
       int slot2;
       int slot3;

       Scanner input = new Scanner(System.in);
       System.out.println("WELCOME TO MY SLOT MACHINE. ENTER 1 TO play OR 0 TO EXIT");
       

       do {
            slot1 = (int)(Math.random()*10);
            slot2 = (int)(Math.random()*10);
            slot3 = (int)(Math.random()*10);

            choice = input.nextInt();

             System.out.println(slot1 + " | " +  slot2 + " | " + slot3);
             
            if (slot1 == slot2 || slot1 == slot3 || slot1 == slot3 || slot2 == slot3) {
                System.out.println("TWO OF A KIND!!");

            } else if (slot1 == slot2 && slot1 == slot3) {
                System.out.println("JACKPOT!!!!!!!!!!!!");
                } else {
                    System.out.println("BETTER LUCK NEXT TIME ENTER 1 TO CONTINUE OR 0 TO EXIT");
                }

       } while (choice != 0);

    
     if (choice == 0) {
        System.out.println("THANKS FOR PLAYING");

    }
}
}