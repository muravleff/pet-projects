package tasktracker;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaskTracker {

    private static final List<Task> TASKS = new ArrayList<>();
    private static long nextId = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("Трекер задач");
            System.out.println("1 - Добавить задачу");
            System.out.println("2 - Показать задачи");
            System.out.println("3 - Отметить задачу выполненной");
            System.out.println("4 - Удалить задачу");
            System.out.println("0 - Выход");
            System.out.print("Выберите действие: ");

            String command = scanner.nextLine();

            switch (command) {
                case "1" -> addTask(scanner);
                case "2" -> showTasks();
                case "3" -> markTaskDone(scanner);
                case "4" -> deleteTask(scanner);
                case "0" -> {
                    System.out.println("Программа завершена");
                    return;
                }
                default -> System.out.println("Неизвестная команда");
            }
        }
    }

    private static void addTask(Scanner scanner) {
        System.out.print("Введите название задачи: ");
        String title = scanner.nextLine();
        if (title.isBlank()) {
            System.out.println("Название не может быть пустым");
            return;
        }
        TASKS.add(new Task(nextId++, title));
        System.out.println("Задача добавлена");
    }

    private static void showTasks() {
        if (TASKS.isEmpty()) {
            System.out.println("Задач пока нет");
            return;
        }
        for (Task task : TASKS) {
            System.out.println(task.id + ". " + task.title + " [" + task.status + "]");
        }
    }

    private static void markTaskDone(Scanner scanner) {
        Task task = findTaskById(scanner);
        if (task == null) {
            return;
        }
        task.status = "ВЫПОЛНЕНА";
        System.out.println("Задача обновлена");
    }

    private static void deleteTask(Scanner scanner) {
        Task task = findTaskById(scanner);
        if (task == null) {
            return;
        }
        TASKS.remove(task);
        System.out.println("Задача удалена");
    }

    private static Task findTaskById(Scanner scanner) {
        System.out.print("Введите id задачи: ");
        long id = Long.parseLong(scanner.nextLine());
        for (Task task : TASKS) {
            if (task.id == id) {
                return task;
            }
        }
        System.out.println("Задача не найдена");
        return null;
    }

    private static class Task {
        private final long id;
        private final String title;
        private String status;

        private Task(long id, String title) {
            this.id = id;
            this.title = title;
            this.status = "НОВАЯ";
        }
    }
}
