import java.util.ArrayList;
import java.util.List;

public class TaskService {
    private static  TaskMemory taskMemory;

    public TaskService(TaskMemory taskMemory) {
        this.taskMemory = taskMemory;
    }

    private static boolean createTask(String title, String category, String date)
    {
        if(title == null)
        {
            System.out.println("Title is null");
            return false;
        }
        if(category == null)
        {
             category = "general";
        }
        taskMemory.add(new Task(title,category,date));
        return true;
    }
    private static List<Task> getAllTasks()
    {
     return taskMemory.findAll();
    }
    private static List<Task> getByCategory(String category)
    {
        ArrayList<Task> list = new ArrayList<>();
        for(var T : taskMemory.findAll())
        {
            if(T.getCategory().equals(category))
            {
                list.add(T);
            }
        }
        return list;
    }
    private static boolean markDone(int id)
    {
        taskMemory.makeDone(id);
        return true;
    }
    private static boolean deleteTask(int id)
    {
        return taskMemory.remove(id);

    }

}
