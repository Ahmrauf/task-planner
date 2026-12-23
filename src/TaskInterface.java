import java.util.List;

public interface TaskInterface {
    boolean add(Task task);
    boolean remove(int id);
    List<Task> findAll();
    Task findById(int id);
    void makeDone(int id);
}
