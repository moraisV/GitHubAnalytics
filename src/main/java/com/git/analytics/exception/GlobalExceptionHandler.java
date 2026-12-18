@RestControllerAdvice
public class GlobalExceptionHandler {

    //User not found
    @ExceptionHandler(GitHubUserNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleUserNotFound(
            GitHubUserNotFoundException ex) {

        ProblemDetail problem =
                ProblemDetail.forStatus(HttpStatus.NOT_FOUND);

        problem.setDetail(ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(problem);
    }

    //GitAPI not avaliable
    @ExceptionHandler(GitHubUnavailableException.class)
    public ResponseEntity<ProblemDetail> gitAPIUnavailable(
            GitHubUnavailableException ex) {

        ProblemDetail problem =
                ProblemDetail.forStatus(HttpStatus.BAD_GATEWAY);

        problem.setDetail(ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.BAD_GATEWAY)
                .body(problem);
    }
}