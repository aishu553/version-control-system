import java.util.Scanner;

public class Main {
    static String folder;

    static void cmd() {
        System.out.print("$"+folder + "> ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("======= Welcome to VCS =======");
        System.out.println("Commands:");
        System.out.println("1. add");
        System.out.println("2. commit");
        System.out.println("3. log");
        System.out.println("4. checkout");
        System.out.println("5. exit");
        System.out.print("Enter folder name: ");
        folder = sc.nextLine();
        Repository.init(folder);

        while (true) {
            cmd();
            String input = sc.nextLine();
            String command = input.split(" ")[0];
            String others = input.substring(input.indexOf(" ") + 1);

            switch (command) {
                case "add":
                    StagingArea.add(others);
                    break;
                case "commit": 
                    Commit.commit(others);
                    break;
                case "log":
                    Commit.log();
                    break;
                case "checkout":
                    Commit.checkout(others);
                    break;
                case "exit":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid command");
            }
        }
    }
}