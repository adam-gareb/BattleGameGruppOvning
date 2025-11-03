import java.util.*;

public class Main {
    public static void main(String[] args) {
        Weapon voidBlade = new Weapon("Void Blade", 20, 10);
        Weapon unholyConsumer = new Weapon("Unholy Consumer", 90, 120);

        Scanner scan = new Scanner(System.in);

        System.out.println("Welcome to a game of life and death...\n");

        // System.out.printf("Choose weapon: ", );
        // System.out.println(input);

        // System.out.println("We have... \n");
        // System.out.printf("""
        //         Weapon Name: %s
        //         Attack Damage: %d
        //         Price: %d
        //             """, voidBlade.getWeaponName(), voidBlade.getAttack(), voidBlade.getPrice());
        // System.out.println("");
        // System.out.printf("""
        //         Weapon Name: %s
        //         Attack Damage: %d
        //         Price: %d
        //             """, unholyConsumer.getWeaponName(), unholyConsumer.getAttack(), unholyConsumer.getPrice());

        // if (input.equals("exit")) {
        // break;
        // }

        System.out.println("Player 1: Choose name");
        String name1 = scan.nextLine();
        Robot player1 = new Robot(name1);

        System.out.println("Player 2: Choose name");
        String name2 = scan.nextLine();
        Robot player2 = new Robot(name2);
        

        // System.out.println("\nPrepare for battle!\nWhat will you do");

        int roundCounter = 0;
        boolean keepGoing = true;
        boolean player1Fled = false;
        boolean player2Fled = false;
        do{

            while (true) {
                System.out.printf("%nTime to prepare for battle...");

                boolean play1Done = false;
                boolean play2Done = false;

                System.out.printf("%n%s, what will you do?%n", player1.getName());
                System.out.printf("%n1. Get ready for battle%n2. Browse Shop%n");
                String action = scan.nextLine();
                if (action.equals("1")) {
                    play1Done = true;
                }
                if (action.equals("2")) {
                    System.out.println("Shop is closed right now...");
                }

                System.out.println("");

                System.out.printf("%n%s, what will you do?", player2.getName());
                System.out.printf("%n1. Get ready for battle%n2. Browse Shop%n");
                String action2 = scan.nextLine();
                if (action.equals("1")) {
                    play2Done = true;
                }
                if (action.equals("2")) {
                    System.out.println("Shop is closed right now...");
                }


                if (play1Done == true && play2Done == true) {
                    break;
                }
            }

            while (true) {
                roundCounter++;
                System.out.printf("%n%n%s: What will you do?", player1.getName());
                System.out.printf("%n%n1. Attack %s %n2. Heal%n3. Dodge %n4. Flee%n%n", player2.getName());
    
                String input = scan.nextLine();
    
                if (input.equals("1")) {
                    player2.wound();
                    System.out.printf("%n%s has %d health left.%n", player2.getName(), player2.getHealth());
    
                }
                if (input.equals("2")) {
                    player1.heal();
                    System.out.printf("You healed for %d!",player1.getHealth());
                    System.out.printf("%n%s has %d health left.", player1.getName(), player1.getHealth());
                }
                if (input.equals("3")){
                    System.out.println("Not available yet...");
                }
                if (input.equals("4")) {
                    System.out.println("Scaredy cat!");
                    player1Fled = true;
                    break;
                }


                if (player2.getHealth() <= 0) {
                    System.out.printf("%n%s died.%n", player2.getName());
                    break;
                }

    
                System.out.printf("%n%n%s: What will you do?", player2.getName());
                System.out.printf("%n%n1. Attack %s %n2. Heal%n3. Dodge %n4. Flee%n%n", player1.getName());
    
                input = scan.nextLine();
    
                if (input.equals("1")) {
                    player1.wound();
                    System.out.printf("%n%s has %d health left.", player1.getName(), player1.getHealth());
                }
                 if (input.equals("2")) {
                    player2.heal();
                    System.out.printf("You healed for %d!",player2.getHealth());
                    System.out.printf("%n%s has %d health left.", player2.getName(), player2.getHealth());
                }
                if (input.equals("3")){
                    System.out.println("Not available yet...");
                }
                if (input.equals("4")) {
                    System.out.println("Scaredy cat!");
                    player2Fled = true;
                    break;
                }

                if (player1.getHealth() <= 0) {
                    System.out.printf("%n%s died.%n", player1.getName());
                    break;
                }

    
                System.out.println("\n\n");
    
                // player1.wound();
                // player1.wound(voidBlade.getAttack());
                // player1.wound(unholyConsumer.getAttack());
                // player2.wound(voidBlade.getAttack());
                // player2.wound(unholyConsumer.getAttack())
    
                // System.out.printf("You now have %d health left", player1.getHealth());
                keepGoing = false;
            }
        
        
    } while(keepGoing = false);

    if (player1.getHealth() > player2.getHealth()) {
        System.out.printf(
                "%s has %d points, %s has %d points. The winner is %s!%nTotal rounds: %d", 
                player1.getName(),
                player1.getHealth(), 
                player2.getName(),
                player2.getHealth(),
                player1.getName(),
                roundCounter);
    }
    else if (player2.getHealth() > player1.getHealth()){
        System.out.printf(
                "%s has %d points, %s has %d points. The winner is %s!%nTotal rounds: %d", 
                player2.getName(),
                player2.getHealth(), 
                player1.getName(),
                player1.getHealth(),
                player1.getName(),
                roundCounter);
    } else if (player1.getHealth() == player2.getHealth() && player1Fled == true) {
        System.out.printf(
                "%s has %d points, %s has %d points. The winner is %s!%nTotal rounds: %d", 
                player2.getName(),
                player2.getHealth(), 
                player1.getName(),
                player1.getHealth(),
                player2.getName(),
                roundCounter);
    }

    scan.close();
   }
}



//     boolean dodged = player1.dodge();
                //     if (dodged == true) {
                //         System.out.println("You dodged the attack!");
                //     } 
                //     else {
                //         System.out.println("Your dodge attempt failed!");
                //     }
                // }