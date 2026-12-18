public class GitHubUnavailableException extends RuntimeException {

    public GitHubUnavailableException(Throwable cause) {
        super("GitHub API is temporarily unavailable", cause);
    }
}