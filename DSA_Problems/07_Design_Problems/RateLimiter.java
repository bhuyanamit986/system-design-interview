import java.util.HashMap;
import java.util.Map;

/**
 * Rate Limiter — Token Bucket Algorithm
 *
 * APPROACH: Token Bucket per User
 * - Each user/client has a bucket with: maxTokens, currentTokens, lastRefillTimestamp.
 * - On request: refill tokens based on elapsed time, then check if token available.
 * - If token available, consume one and allow. Otherwise, reject.
 *
 * Configuration: maxTokens (burst capacity), refillRate (tokens per second).
 *
 * Time: O(1) per request   Space: O(number of users)
 */
public class RateLimiter {

    private static class Bucket {
        double tokens;
        long lastRefillTime;

        Bucket(double tokens, long time) {
            this.tokens = tokens;
            this.lastRefillTime = time;
        }
    }

    private final int maxTokens;
    private final double refillRatePerMs;
    private final Map<String, Bucket> buckets;

    public RateLimiter(int maxTokens, double tokensPerSecond) {
        this.maxTokens = maxTokens;
        this.refillRatePerMs = tokensPerSecond / 1000.0;
        this.buckets = new HashMap<>();
    }

    public boolean allowRequest(String clientId) {
        return allowRequest(clientId, System.currentTimeMillis());
    }

    public boolean allowRequest(String clientId, long currentTimeMs) {
        Bucket bucket = buckets.computeIfAbsent(clientId,
            k -> new Bucket(maxTokens, currentTimeMs));

        long elapsed = currentTimeMs - bucket.lastRefillTime;
        bucket.tokens = Math.min(maxTokens, bucket.tokens + elapsed * refillRatePerMs);
        bucket.lastRefillTime = currentTimeMs;

        if (bucket.tokens >= 1.0) {
            bucket.tokens -= 1.0;
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        RateLimiter limiter = new RateLimiter(5, 1.0); // 5 burst, 1 token/sec

        long now = 1000;
        for (int i = 0; i < 7; i++) {
            System.out.println("Request " + (i+1) + ": " + limiter.allowRequest("user1", now));
        }
        // First 5 allowed (burst), 6th and 7th denied

        now += 2000; // 2 seconds later, 2 tokens refilled
        System.out.println("After 2s, Request: " + limiter.allowRequest("user1", now)); // true
        System.out.println("After 2s, Request: " + limiter.allowRequest("user1", now)); // true
        System.out.println("After 2s, Request: " + limiter.allowRequest("user1", now)); // false
    }
}
