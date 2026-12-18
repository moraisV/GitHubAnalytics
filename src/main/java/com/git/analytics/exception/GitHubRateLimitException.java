public class GitHubRateLimitException extends RuntimeException {

    public GitHubRateLimitException(Throwable cause) {
        super("GitHub API rate limit exceeded", cause);
    }
}