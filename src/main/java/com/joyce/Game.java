package com.joyce;

import java.util.Scanner;

public class Game {
    private int wolf;
    private int sheep;
    private char[] plateau;
    private final String plateauWin;
    private static final String PAD = "\uD83C\uDFAE"; // 🎮
    private static final String LOUP   = "\uD83D\uDC3A"; // 🐺
    private static final String MOUTON = "\uD83D\uDC11"; // 🐑
    private static final String VIDE   = "\u2B1C";       // ⬜
    private static final String RESET  = "\u001B[0m";
    private static final String RED    = "\u001B[31m";
    private static final String YELLOW = "\u001B[33m";

    public Game(int wolf, int sheep) {
        this.wolf = wolf;
        this.sheep = sheep;
        plateau = new char[wolf + sheep + 1];
        int i = 0;
        for (i = 0; i < wolf; i++) {
            plateau[i] = 'W';
        }
        plateau[i] = '_';

        for (i = wolf + 1; i < wolf + 1 + sheep; i++) {
            plateau[i] = 'S';

        }
        String plateauinverse = "";
        for ( i = 0; i < plateau.length; i++) {
            plateauinverse += plateau[plateau.length - 1 - i];
        }
        plateauWin = plateauinverse;
    }

    public void display() {
    System.out.println("\n" + PAD + " Plateau actuel :");
    for (int i = 0; i < plateau.length; i++) {
        System.out.print(i + "  ");
    }
    System.out.println();

    for (int i = 0; i < plateau.length; i++) {
        char c = plateau[i];
        switch (c) {
            case 'W':
                System.out.print(LOUP+" ");
                break;
            case 'S':
                System.out.print(MOUTON+" ");
                break;
            case '_':
                System.out.print(VIDE+" ");
                break;
        }
    }
    System.out.println("\n");
}

    public boolean move(int index) {
        if (index < 0 || index >= plateau.length) {
            return false;
        }
        char animal = plateau[index];
        if (animal == 'W') {
            return permuter(index, 1);
        } else if (animal == 'S') {
            return permuter(index, -1);
        } 
        return false; 
    }

    private boolean permuter (int index, int sens) {
        int nextposition = index + sens;
        if (nextposition < 0 || nextposition >= plateau.length) {
            return false;
        }
        char animal = plateau[nextposition];
        if (animal == '_') {
            plateau[nextposition] = plateau[index] ; 
            plateau[index] = '_';
            return true;
        } else {
            if (plateau[index] == animal) {
                return false;
            } else {
                int nextpositionJump = nextposition + sens;
                if (nextpositionJump < 0 || nextpositionJump >= plateau.length) {
                    return false;
                }
               if( plateau[nextpositionJump] == '_') {
                plateau[nextpositionJump] = plateau[index] ; 
                plateau[index] = '_';
                return true;
               }else{
                return false ; 
               }

            }
        }
    }

    public boolean isLost() {
        return String.valueOf(plateau).contains("SWS");
    }

    public boolean isWon() {
        return String.valueOf(plateau).equals(plateauWin);
    }

    public void play() {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                display();
                System.out.println("Entrez l'indice de l'animal à déplacer (0-" + (plateau.length - 1) + "): ");
                char move = scanner.next().charAt(0);
                int index = Integer.parseInt(String.valueOf(move));
                if (move(index)) {
                    if (isLost()) {
                        System.out.println(RED + "💀 T'es qu'une merde !" + RESET);
                        break;
                    } else if (isWon()) {
                        System.out.println(YELLOW + "🎉 T'es génial !"+ RESET);
                        break;
                    }

                } else {
                    System.out.println(RED + "💀 ERREUR : Mouvement invalide !"+ RESET);
                }
            }
        } catch (Exception e) {
            System.exit(0);
        }

    }
}
