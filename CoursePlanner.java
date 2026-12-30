public class CoursePlanner implements EnrollmentService {
    private final Course[] courses;

    CoursePlanner(Course... courses) { this.courses = courses; }

    @Override
    public void join(Student student, Course course) throws EnrollmentException {
        if (!student.canJoin(course))
            throw new EnrollmentException("Cannot join " + course.getName());
        student.enroll(course);
    }

    void printAvailable(Student student) {
        for (Course course : courses) {
            if (student.canJoin(course)) System.out.println("Available: " + course.getName());
        }
    }
}
