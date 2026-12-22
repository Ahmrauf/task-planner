import java.util.ArrayList;
import java.util.List;

public class TaskMemory implements TaskInterface {
    ArrayList<Task> memory = new ArrayList<>();

    @Override
    public boolean add(Task task) {
        memory.add(task);
        return true;
    }

    @Override
    public boolean remove(int id) {
        return memory.remove(findById(id));
    }

    @Override
    public List<Task> findAll() {
        return memory;
    }

    @Override
    public Task findById(int id) {
        for(var t : memory){
            if(t.getId() == id){
                return t;
            }
        }
        return null;
    }

    @Override
    public boolean makeDone(int id) {
        findById(id).setDone(true);
        return true;

    }
}
