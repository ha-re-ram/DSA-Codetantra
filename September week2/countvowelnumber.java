import java.util.Scanner;
public class countvowelnumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String input = scanner.nextLine();
            int vowelCount = 0;
            
            for (char c : input.toCharArray()) {
                if (isVowel(c)) {
                    vowelCount++;
                }
            }
            
            System.out.println("Number of vowels: " + vowelCount);
        }
    }

    private static boolean isVowel(char c) {
        char lowerC = Character.toLowerCase(c);
        return lowerC == 'a' || lowerC == 'e' || lowerC == 'i' || lowerC == 'o' || lowerC == 'u';
    }
}
