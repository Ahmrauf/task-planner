public class Task {
    private int id = lastId;
    private static int lastId = 1;
    private String name;
    private String category;
    private boolean isDone;
    private String date;

    public Task(String name, String category, String date) {
        lastId += 1;
        this.name = name;
        this.category = category;
        this.isDone = false;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public boolean isDone() {
        return isDone;
    }

    public String getDate() {
        return date;
    }

    public void setDone(boolean done) {
        isDone = done;
    }

    @Override
    public String toString() {
        return "%d.name:%s, category:%s,isDone:%b,date:%s".formatted(id,name, category, isDone, date);
    }
}
