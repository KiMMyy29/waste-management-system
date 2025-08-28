package service;
import model2.collector;
import java.util.List;
import java.util.ArrayList;

public class CollectorService {
    private final List<collector> collectors = new ArrayList<>();
    private int nextId = 1;

    public collector register(String name, String contactNumber) {
        collector c = new collector(nextId++, name, contactNumber);
        collectors.add(c);
        return c;
    }

    public List<collector> getAll() {
        return collectors;
    }
    public List<collector> getCollectors(){
        return collectors;
    }
}
