public interface EnrollmentService {
    void join(Student student, Course course) throws EnrollmentException;
}
