import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ведите строку");
        String str = scanner.nextLine();
        System.out.println("Введите число совпадений");
        int amount = scanner.nextInt();

        List<String> result = getStrings(str, amount);

        if (result.isEmpty()) {
            System.out.printf("Слов, повторяющихся %d раз нет%n", amount);
        } else {
            System.out.printf("Слова повторяющиеся %d раз:%n", amount);
            for (String word : result) {
                System.out.println(word);
            }
        }
    }

    private static List<String> getStrings(String str, int amount) {
        String[] splitStr = str.split(" ");

        HashMap<String, Integer> count = new HashMap<>();

        for (String word : splitStr) {
            String cleanedWord = word.replaceAll("[^a-zA-Zа-яА-Я]", "").toLowerCase();
            count.put(cleanedWord, count.getOrDefault(cleanedWord, 0) + 1);
        }

        List<String> result = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : count.entrySet()) {
            if (entry.getValue() == amount) {
                result.add(entry.getKey());
            }
        }
        return result;
    }
}
