import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
public class Main {
    static String file="tasks.txt";
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();
        try {
            File f = new File(file);
            if (!f.exists()) {
                f.createNewFile();
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                tasks.add(line);
            }
            reader.close();

            if (!tasks.isEmpty()) {
                System.out.println("Current Tasks:");
                for (int i = 0; i < tasks.size(); i++) {
                    System.out.println((i + 1) + ". " + tasks.get(i));
                }

            }

        } catch (IOException e) {
            System.out.println("error occured");
        }

        int choice;
        do{ System.out.println("Choose an option:");
            System.out.println("1. Add Task\n2. View Tasks\n3. delete Task\n4. Exit");
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("Enter task to add:");
                    tasks.add(scanner.nextLine());
                    break;
                case 2:
                    System.out.println("Current Tasks:");
                    for (int i = 0; i < tasks.size(); i++) {
                        System.out.println((i + 1) + ". " + tasks.get(i));
                    }
                    break;
                case 3:
                    System.out.println("Enter task number to delete:");
                    int taskNumber = scanner.nextInt();
                    if (taskNumber > 0 && taskNumber <= tasks.size()) {
                        tasks.remove(taskNumber - 1);
                        System.out.println("Task deleted successfully.");
                    } else {
                        System.out.println("Invalid task number.");
                    }
                    break;
                case 4:
                    System.out.println("thank you for running the code");

                default:
                    break;
            }
        }while(choice!=4);
        scanner.close();
        try(FileWriter writer=new FileWriter(file);){
            for (String task : tasks) {
                writer.write(task + "\n");
            }

        } catch (IOException e) {
            System.out.println("An error occurred while saving tasks:");
        }
    }
}
