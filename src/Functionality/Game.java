package Functionality;

import GameCharacter.*;

import java.util.*;


public class Game {
    public static void GameStart()
    {
        ArrayList<Player> playerList= GameFunctions.chooseYourCharacter();
        Player p = playerList.getFirst();
        p.turn = true;
        GameFunctions.actionPhase(playerList);
    }
}
