public class CoursePlannerApp {
    private final Student student = new Student();
    private final Course basics = new Course("Java Basics");
    private final Course oop = new Course("OOP", "Java Basics");
    private final Course advanced = new Course("Advanced Java", "OOP");
    private final CoursePlanner planner = new CoursePlanner(basics, oop, advanced);

    public static void main(String[] args) {
        new CoursePlannerApp().runDemo();
    }

    private void runDemo() {
        planner.printAvailable(student); 
        tryToJoin(basics);              
        tryToJoin(oop);                  
        student.finish(basics);
        planner.printAvailable(student); 
        tryToJoin(advanced);             
    }

    private void tryToJoin(Course course) {
        try {
            planner.join(student, course);
            System.out.println("Joined " + course.getName());
        } catch (EnrollmentException error) {
            System.out.println(error.getMessage());
        }
    }
}
