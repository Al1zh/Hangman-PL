import java.util.*;

public class Hangman {
    private static final String[] WORDS = {
            "ПРОГРАММИРОВАНИЕ", "КОМПЬЮТЕР", "АЛГОРИТМ",
            "РАЗРАБОТКА", "ИНТЕРФЕЙС", "ПЕРЕМЕННАЯ", "БИБЛИОТЕКА"
    };

    private static final String[] HANGMAN_PICS = {
            "  +---+\n  |   |\n      |\n      |\n      |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n      |\n      |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n  |   |\n      |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n /|   |\n      |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n      |\n========="
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String secretWord = WORDS[random.nextInt(WORDS.length)];
        char[] guessedWord = new char[secretWord.length()];
        Arrays.fill(guessedWord, '_');

        Set<Character> usedLetters = new HashSet<>();
        int mistakes = 0;
        int maxMistakes = HANGMAN_PICS.length - 1;

        System.out.println("ИГРА «ВИСЕЛИЦА»");

        while (mistakes < maxMistakes && hasHiddenLetters(guessedWord)) {
            System.out.println("\n" + HANGMAN_PICS[mistakes]);
            System.out.print("Слово: ");
            for (char c : guessedWord) {
                System.out.print(c + " ");
            }
            System.out.println("\nИспользованные буквы: " + usedLetters);
            System.out.println("Осталось попыток: " + (maxMistakes - mistakes));

            System.out.print("Введите букву: ");
            if (!scanner.hasNextLine()) break;
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Ввод не может быть пустым!");
                continue;
            }

            input = input.toUpperCase(Locale.ROOT);

            if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
                System.out.println("Пожалуйста, введите одну букву!");
                continue;
            }

            char letter = input.charAt(0);

            if (usedLetters.contains(letter)) {
                System.out.println("Вы уже вводили эту букву!");
                continue;
            }

            usedLetters.add(letter);

            if (secretWord.indexOf(letter) >= 0) {
                System.out.println("Есть такая буква!");
                for (int i = 0; i < secretWord.length(); i++) {
                    if (secretWord.charAt(i) == letter) {
                        guessedWord[i] = letter;
                    }
                }
            } else {
                System.out.println("Такой буквы нет!");
                mistakes++;
            }
        }

        System.out.println("\n" + HANGMAN_PICS[mistakes]);
        if (!hasHiddenLetters(guessedWord)) {
            System.out.println("Поздравляем! Вы победили! Загаданное слово: " + secretWord);
        } else {
            System.out.println("Вы проиграли! Загаданное слово было: " + secretWord);
        }

        scanner.close();
    }

    private static boolean hasHiddenLetters(char[] word) {
        for (char c : word) {
            if (c == '_') return true;
        }
        return false;
    }
}