
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class todo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        File todofile = new File("todo.txt");
        boolean Exit = true;
        try {
            todofile.createNewFile();
            System.out.println("File is created");

        } catch (Exception e) {
            System.out.println("File not created");

        }
        while (Exit == true) {
            System.out.println("kindly Select what you want to do");
            System.out.println("1.ADD A TASK");
            System.out.println("2.Remove a task");
            System.out.println("3.Update a task");
            System.out.println("4.View the List");
            System.out.println("5.Exit");
            int select = sc.nextInt();

            if (select == 1) {
                sc.nextLine();
                System.out.println("tell m what you want to add");
                String add = sc.nextLine();
                System.out.println(add);

                try (FileWriter fw = new FileWriter("todo.txt", true)) {
                    fw.write(add + "\n");
                    System.out.println("task is written");

                } catch (IOException e) {
                    System.out.println("file is acessable");
                    e.printStackTrace();
                }
            } else if (select == 4) {
                try {
                    String content = Files.readString(Path.of("todo.txt"));
                    System.out.println(content);

                } catch (Exception e) {
                    System.out.println("Errors occurs while loading read file");
                }

            } else if (select == 2) {
                try {
                    List<String> lines = new ArrayList<>(Files.readAllLines(Path.of("todo.txt")));
                    for (int i = 0; i < lines.size(); i++) {
                        System.out.println((i + 1) + " . " + lines.get(i));
                    }
                    System.out.println("Tell me Wich you want to delete just line Number line ");
                    int num = Integer.parseInt(sc.nextLine());

                    if (num >= 1 && num <= lines.size()) {
                        String removed = lines.remove(num - 1);

                        FileWriter fw1 = new FileWriter("todo.txt", false);
                        for (String line : lines) {
                            fw1.write(line + "\n");
                        }
                        fw1.close();

                    } else {
                        System.out.println("task is deleted");
                    }

                } catch (Exception e) {
                    System.out.println("error in the task delete");

                }
            } else if (select == 5) {
                Exit = false;
            }
        }
    }

}
