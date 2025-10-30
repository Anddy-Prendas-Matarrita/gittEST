package util;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class RateLimitInfo {
    private int limit;
    private int remaining;
    private long resetEpochSeconds;

    public RateLimitInfo(int limit, int remaining, long resetEpochSeconds) {
        this.limit = limit;
        this.remaining = remaining;
        this.resetEpochSeconds = resetEpochSeconds;
    }

    public int getLimit() {
        return limit;
    }

    public int getRemaining() {
        return remaining;
    }

    public long getResetEpochSeconds() {
        return resetEpochSeconds;
    }

    public String getFormattedResetTime() {
        Instant resetTime = Instant.ofEpochSecond(resetEpochSeconds);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss")
                .withZone(ZoneId.systemDefault());
        return formatter.format(resetTime);
    }

    @Override
    public String toString() {
        return String.format("Límite: %d, Restantes: %d, Reinicio: %s",
                limit, remaining, getFormattedResetTime());
    }
}
