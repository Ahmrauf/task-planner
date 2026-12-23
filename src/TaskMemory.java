import java.util.ArrayList;
import java.util.List;

public class TaskMemory implements TaskInterface {
    private final ArrayList<Task> memory = new ArrayList<>();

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
        List<Task> list = new ArrayList<>();
        if(memory.isEmpty()) {
            System.out.println("Memory is empty");
            return null;
        }
        list.addAll(memory);
        return list;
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
    public void makeDone(int id) {
        findById(id).setDone(true);

    }
}
