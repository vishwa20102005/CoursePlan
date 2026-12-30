import java.util.HashSet;

public class Student {
    private final HashSet<String> joined = new HashSet<>();
    private final HashSet<String> completed = new HashSet<>();

    boolean canJoin(Course course) {
        String name = course.getName();
        return !joined.contains(name) && !completed.contains(name)
                && completed.containsAll(course.getPrerequisites());
    }

    void enroll(Course course) { joined.add(course.getName()); }

    void finish(Course course) {
        if (joined.remove(course.getName())) completed.add(course.getName());
    }
}
