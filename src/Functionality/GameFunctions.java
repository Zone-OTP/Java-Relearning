package Functionality;

import GameCharacter.*;


import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;


public class GameFunctions {

    public static ArrayList<Player> chooseYourCharacter(){
        Scanner scanner = new Scanner(System.in);

        ArrayList<Player> characters = new ArrayList<Player>(List.of(new Barbarian(),new Wizard(),new Ranger()));


        ArrayList<Player> playerList = new ArrayList<Player>();
        System.out.println("Player 1 CHOOSE YOUR CHARACTER!");
        characterDisplay(scanner, characters, playerList);

        System.out.println("Player 2 CHOOSE YOUR CHARACTER!");
        characterDisplay(scanner, characters, playerList);

        return  playerList;
    }

    public static void characterDisplay(Scanner scanner, ArrayList<Player> characters, ArrayList<Player> playerList) {
        for(int i = 0; i < characters.size(); i++){
            System.out.println("AT INDEX " + i + ": " + characters.get(i).getClass().getSimpleName());
            Player player = characters.get(i);
            GameFunctions.displayCharacterStats(player);
        }
        try {
            int choice = scanner.nextInt();
            Player p1 = characters.get(choice);
            characters.remove(choice);
            playerList.add(p1);
        }catch(InputMismatchException e){System.out.println(e.getMessage());}
    }

    public static void turnSwap(Player p1, Player p2) {
        p2.turn = !p2.turn;
        p1.turn = !p1.turn;
    }

    public static void displayCharacterStats(Player target) {
        System.out.println("--- " + target.getClass().getSimpleName() + " Stats ---");
        Class<?> cls = target.getClass();
        while (cls != null && cls != Object.class) {

            for(Field field : cls.getDeclaredFields()) {
                try {
                    field.setAccessible(true);
                    Object value = field.get(target);
                    System.out.println("  " + field.getName() + ": " + value);
                }catch (IllegalAccessException e){
                    System.out.println("  " + field.getName() + ": <error>");
                }
            }
            cls = cls.getSuperclass();

        }
        System.out.println("---------------------");
    }

    public static void clearConsole() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void actionPhase(ArrayList<Player> playerList){
        Scanner scanner = new Scanner(System.in);
        Player p1 = playerList.get(0);
        Player p2 = playerList.get(1);


        while ((p1.hp >= 0) && (p2.hp >= 0)) {

            Player currentPlayer = null;
            Player targetPlayer = null;
            if(p1.turn){currentPlayer = p1; targetPlayer = p2; }
            if(p2.turn){currentPlayer = p2; targetPlayer = p1; }
            assert currentPlayer != null;

            clearConsole();
            displayCharacterStats(targetPlayer);
            System.out.println("---THIS IS YOU!---");
            displayCharacterStats(currentPlayer);

            System.out.println("---Perform an Action!---");
            System.out.println("1: Perform an Attack!");
            System.out.println("2: Perform a Defence!");
            System.out.println("3: Perform a Buff!");
            System.out.println("4: Perform a DeBuff!");
            System.out.println("5: Perform a Supper Attack!");
                try{
                    int choice = scanner.nextInt();
                    switch(choice){
                        case 1:
                            System.out.println("Performed an Attack!");
                            currentPlayer.useAttack(targetPlayer);
                            break;
                        case 2:
                            System.out.println("Performed a Defence!");
                            currentPlayer.useDefend(currentPlayer);
                            clearConsole();
                            break;
                        case 3:
                            System.out.println("Performed a Buff!");
                            currentPlayer.buffSelf(currentPlayer);
                            break;
                        case 4:
                            System.out.println("Performed a DeBuff!");
                            currentPlayer.deBuffEnemy(targetPlayer);
                            break;
                        case 5:
                            System.out.println("Performed a Supper Attack!");
                            currentPlayer.useSuper(targetPlayer);
                            break;
                    }
                    turnSwap(p1, p2);

                }catch (Exception e){}

        }

    }

}
