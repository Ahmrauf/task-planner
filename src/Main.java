import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final TaskService ts = new TaskService(new TaskMemory());

    public static void main(String[] args) {

        boolean done = true;
        System.out.println("""
                Welcome to TaskPlanner
                Below are control numbers
                0.See all tasks
                1.Add Task
                2.Delete task
                3.Sort tasks by category
                4.exit""");
        String answer = input.nextLine();
        do {
            switch (answer) {
                case "0" -> ts.getAllTasks().forEach(s -> System.out.println(s));
                case "1"-> {
                    System.out.println("Enter name, category and date for exmpl 21/12/27 (use , between answers please)");
                    String rawAnswer = input.nextLine();
                    String[] result = rawAnswer.split(",");
                    System.out.println(ts.createTask(result[0], result[1].strip().toLowerCase(), result[2]) ? "Done!" : "Failed!");
                }
                case "2" -> {
                    System.out.print("Enter task id: ");
                    String id =  input.nextLine();
                    System.out.println(ts.deleteTask(Integer.parseInt(id)) ? "Done!" : "Use valid id!");
                }
                case "3" -> {
                    System.out.print("Enter tasks category: ");
                    String category = input.nextLine();
                    ts.getByCategory(category.strip().toLowerCase()).forEach(t -> System.out.println(t.toString()));
                }
                case "4" -> {
                    System.out.println("See you later!");
                    done = false;
                }
                default -> {
                    System.out.println("Invalid input!");
                }
            }
            answer = input.nextLine();

        }while (done);

    }
}
