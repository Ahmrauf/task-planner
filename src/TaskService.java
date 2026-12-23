import java.util.ArrayList;
import java.util.List;

public class TaskService {
    private final TaskInterface taskInterface;

    public TaskService(TaskInterface taskInterface) {
        this.taskInterface = taskInterface;
    }

    public boolean createTask(String title, String category, String date)
    {
        if(title == null || title.isBlank())
        {
            System.out.println("Title is null");
            return false;
        }
        if(category == null || category.isBlank())
        {
             category = "general";
        }
        taskInterface.add(new Task(title, category, date));
        return true;
    }
    public List<Task> getAllTasks()
    {
     return taskInterface.findAll();
    }
    public List<Task> getByCategory(String category)
    {
        ArrayList<Task> list = new ArrayList<>();
        for(var T : taskInterface.findAll())
        {
            if(T.getCategory().equals(category))
            {
                list.add(T);
            }
        }
        return list;
    }
    public boolean markDone(int id) {
        if (taskInterface.findById(id) == null) {
            return false;
        }
        taskInterface.makeDone(id);
        return true;
    }
    public boolean deleteTask(int id)
    {
        if(taskInterface.findById(id) == null){
            return false;
        }
        taskInterface.remove(id);
        return true;
    }

}
