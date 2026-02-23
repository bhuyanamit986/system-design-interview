import java.util.*;

/**
 * LeetCode 355: Design Twitter
 *
 * APPROACH: HashMap + PriorityQueue (Merge K Sorted Lists pattern)
 * - Each user has a list of tweets (with global timestamp) and a set of followees.
 * - postTweet: add tweet with incremented timestamp.
 * - getNewsFeed: collect tweets from user + all followees, use max-heap to get top 10.
 * - follow/unfollow: modify the followee set.
 *
 * Time: getNewsFeed O(N log K) where N = total tweets from followees, K = # followees
 * Space: O(total users + total tweets)
 */
public class DesignTwitter {

    private static int timestamp = 0;

    private static class Tweet {
        int id, time;
        Tweet next;
        Tweet(int id) {
            this.id = id;
            this.time = timestamp++;
        }
    }

    private Map<Integer, Tweet> tweetHeads;      // userId → head of tweet linked list
    private Map<Integer, Set<Integer>> followees; // userId → set of followed userIds

    public DesignTwitter() {
        tweetHeads = new HashMap<>();
        followees = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        Tweet tweet = new Tweet(tweetId);
        tweet.next = tweetHeads.get(userId);
        tweetHeads.put(userId, tweet);
    }

    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Tweet> maxHeap = new PriorityQueue<>((a, b) -> b.time - a.time);

        Set<Integer> users = new HashSet<>();
        users.add(userId);
        if (followees.containsKey(userId)) users.addAll(followees.get(userId));

        for (int uid : users) {
            Tweet head = tweetHeads.get(uid);
            if (head != null) maxHeap.offer(head);
        }

        List<Integer> feed = new ArrayList<>();
        while (!maxHeap.isEmpty() && feed.size() < 10) {
            Tweet top = maxHeap.poll();
            feed.add(top.id);
            if (top.next != null) maxHeap.offer(top.next);
        }

        return feed;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) return;
        followees.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> set = followees.get(followerId);
        if (set != null) set.remove(followeeId);
    }

    public static void main(String[] args) {
        DesignTwitter twitter = new DesignTwitter();
        twitter.postTweet(1, 5);
        System.out.println(twitter.getNewsFeed(1)); // [5]
        twitter.follow(1, 2);
        twitter.postTweet(2, 6);
        System.out.println(twitter.getNewsFeed(1)); // [6, 5]
        twitter.unfollow(1, 2);
        System.out.println(twitter.getNewsFeed(1)); // [5]
    }
}
