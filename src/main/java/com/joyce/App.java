package com.joyce;


public class App 
{
    public static void main( String[] args )
    {
        System.out.println("Bienvenue dans le jeu des Loups et Moutons !" );
        Game loupvallaha = new Game(3,3);

        loupvallaha.play();
    }
}
