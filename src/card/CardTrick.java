
/**
 * Author: Yashraj Thakor
 * Student ID: 991813236
 * Date: Sept 18, 2025
 * Description: ICE 1 Card Trick
 */



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package card;

/**
 * A class that fills a magic hand of 7 cards with random Card Objects
 * and then asks the user to pick a card and searches the array of cards
 * for the match to the user's card. To be used as starting code in ICE 1
 * @author srinivsi
 */
import java.util.Scanner;

public class CardTrick {

    public static void main(String[] args) {
        
        // Step 1: Create an array of 7 random cards
        Card[] magicHand = new Card[7];

        for (int i = 0; i < magicHand.length; i++) {
            Card c = new Card();
            c.setValue((int) (Math.random() * 13) + 1); // random 1–13
            c.setSuit(Card.SUITS[(int) (Math.random() * 4)]); // random 0–3 suit
            magicHand[i] = c;
        }

        System.out.println("Magic hand contains:");
        for (Card c : magicHand) {
            System.out.println(c.getSuit() + " " + c.getValue());
        }

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a card value (1-13): ");
        int value = input.nextInt();
        System.out.print("Enter a suit (0=Hearts, 1=Diamonds, 2=Clubs, 3=Spades): ");
        int suitIndex = input.nextInt();
        String suit = Card.SUITS[suitIndex];

        boolean found = false;
        for (Card c : magicHand) {
            if (c.getValue() == value && c.getSuit().equals(suit)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Congratulations! Your card is in the magic hand.");
        } else {
            System.out.println("Sorry, your card is not in the magic hand.");
        }
        
        Card luckyCard = new Card();
        luckyCard.setValue(2);
        luckyCard.setSuit("Clubs");

        boolean luckyFound = false;
        for (Card c : magicHand) {
            if (c.getValue() == luckyCard.getValue() && c.getSuit().equals(luckyCard.getSuit())) {
                luckyFound = true;
                break;
            }
        }

        if (luckyFound) {
            System.out.println("Lucky card (" + luckyCard.getValue() + " of " + luckyCard.getSuit() + ") was found! YOU WIN!");
        } else {
            System.out.println("Lucky card not found. Better luck next time!");
        }
    }
}
