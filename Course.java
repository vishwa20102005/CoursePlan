import java.util.Arrays;
import java.util.List;

public class Course {
    private final String name;
    private final List<String> prerequisites;

    Course(String name, String... prerequisites) {
        this.name = name;
        this.prerequisites = Arrays.asList(prerequisites);
    }

    String getName() { return name; }
    List<String> getPrerequisites() { return prerequisites; }
}
