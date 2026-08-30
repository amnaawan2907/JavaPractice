import java.util.Scanner;
public class WordAnalyzer {
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter a word/phrase: ");
        String userIn = sc.nextLine();
        userIn = userIn.trim();
        System.out.println("YOU ENTERED : " + userIn );
        System.out.println("Number of characters: " + userIn.replace(" ","").length());
        System.out.println("First letter: " + userIn.charAt(0));
        System.out.println("Last letter: " + userIn.charAt(userIn.length()-1));
        System.out.println("Your word/phrase in uppercase: " + userIn.toUpperCase());
        System.out.println("Your word/phrase in lowercase: " + userIn.toLowerCase());
        sc.close();
        
        
    }
    
}

