package urlshortener;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;

public class urlshortener {

    private static final Map<String, String> LINKS = new HashMap<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("Сокращатель ссылок");
            System.out.println("1 - Создать короткий код");
            System.out.println("2 - Показать все ссылки");
            System.out.println("3 - Найти ссылку по коду");
            System.out.println("0 - Выход");
            System.out.print("Выберите действие: ");

            String command = scanner.nextLine();

            switch (command) {
                case "1" -> createShortCode(scanner);
                case "2" -> showLinks();
                case "3" -> findUrl(scanner);
                case "0" -> {
                    System.out.println("Программа завершена");
                    return;
                }
                default -> System.out.println("Неизвестная команда");
            }
        }
    }

    private static void createShortCode(Scanner scanner) {
        System.out.print("Введите ссылку: ");
        String url = scanner.nextLine();
        if (url.isBlank()) {
            System.out.println("Ссылка не может быть пустой");
            return;
        }
        String code = UUID.randomUUID().toString().substring(0, 6);
        LINKS.put(code, url);
        System.out.println("Короткий код: " + code);
    }

    private static void showLinks() {
        if (LINKS.isEmpty()) {
            System.out.println("Ссылок пока нет");
            return;
        }
        for (Map.Entry<String, String> entry : LINKS.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    private static void findUrl(Scanner scanner) {
        System.out.print("Введите короткий код: ");
        String code = scanner.nextLine();
        String url = LINKS.get(code);
        if (url == null) {
            System.out.println("Код не найден");
            return;
        }
        System.out.println("Оригинальная ссылка: " + url);
    }
}
