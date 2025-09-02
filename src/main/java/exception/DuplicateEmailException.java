package exception;

public class DuplicateEmailException extends RuntimeException {

    public DuplicateEmailException(String massage) {
        super(massage);
    }
}
