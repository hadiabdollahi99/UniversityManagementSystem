package exception;

public class DuplicateCourseNameException extends RuntimeException{
    public DuplicateCourseNameException(String massage) {
        super(massage);
    }
}
