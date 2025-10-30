package service;

public class ApiException extends Exception {
    private final int statusCode;
    private final String rateLimitReset; 

    public ApiException(String message, int statusCode, String rateLimitReset) {
        super(message);
        this.statusCode = statusCode;
        this.rateLimitReset = rateLimitReset;
    }
    
    public ApiException(String message, Throwable cause) {
        super(message, cause);
        this.statusCode = 0; 
        this.rateLimitReset = null;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getRateLimitReset() {
        return rateLimitReset;
    }
}