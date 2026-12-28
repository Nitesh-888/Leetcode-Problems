package LinkList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;

public class Leetcode355 {
    class Twitter {
        class Node{
            int userId;
            int tweetId;
            Node next;
            Node(int userId, int tweetId){
                this.userId=userId;
                this.tweetId=tweetId;
                this.next=null;
            }
        }
        HashMap<Integer, HashSet<Integer>> followees;
        Node head;
        public Twitter() {
            followees=new HashMap<>();
            head=null;
        }
        
        public void postTweet(int userId, int tweetId) {
            Node newTweet=new Node(userId, tweetId);
            if(head==null){
                head=newTweet;
                return;
            }
            newTweet.next=head;
            head=newTweet;
        }
        
        public List<Integer> getNewsFeed(int userId) {
            HashSet<Integer> hs=followees.getOrDefault(userId, new HashSet<>());
            Node curr=head;
            int i=0;
            List<Integer> ans=new ArrayList<>();
            while(i<10 && curr!=null){
                int currUserId=curr.userId;
                if(currUserId==userId || hs.contains(currUserId)){
                    ans.add(curr.tweetId);
                    i++;
                }
                curr=curr.next;
            }
            return ans;
        }
        
        public void follow(int followerId, int followeeId) {
            followees.putIfAbsent(followerId, new HashSet<>());
            followees.get(followerId).add(followeeId);
        }
        
        public void unfollow(int followerId, int followeeId) {
            if(followees.containsKey(followerId)){
                followees.get(followerId).remove(followeeId);
            }
        }
    }
    /*Instead of one giant global linked list, you store a separate linked list of tweets per user (each stamped with a global incrementing time), and in getNewsFeed:
        1. Push the head (most recent tweet) of userId and each of their K followees into a Max-Heap (PriorityQueue) ordered by time O(K log K).
        2. Pop the newest tweet, add it to ans, and push its .next tweet into the heap—repeating at most 10 times O(10 log K).*/
    // Optimal approach
    class Twitter1 {
        int timestamp=0;
        class tweet{
            int tweetId;
            int time;
            tweet next;
            tweet(int tweetId){
                this.tweetId=tweetId;
                this.next=null;
                this.time=timestamp++;
            }
        }
        HashMap<Integer, HashSet<Integer>> followees;
        //// Maps userId -> head of their own linked list of tweets
        HashMap<Integer, tweet> usertweets;
        public Twitter1() {
            followees=new HashMap<>();
            usertweets=new HashMap<>();
        }
        
        public void postTweet(int userId, int tweetId) {
            tweet newTweet=new tweet(tweetId);
            newTweet.next=usertweets.get(userId);;
            usertweets.put(userId, newTweet);
        }
        
        public List<Integer> getNewsFeed(int userId) {
            List<Integer> ans=new ArrayList<>();
            HashSet<Integer> followings=followees.getOrDefault(userId, new HashSet<>());
            PriorityQueue<tweet> pq=new PriorityQueue<>((a, b) -> b.time-a.time);
            if(usertweets.containsKey(userId)) pq.add(usertweets.get(userId));
            for(int id:followings){
                if(usertweets.containsKey(id)){
                    pq.add(usertweets.get(id));
                }
            }
            int n=0;
            while (!pq.isEmpty() && n<10) {
                tweet curr=pq.remove();
                ans.add(curr.tweetId);
                n++;
                if(curr.next!=null){
                    pq.add(curr.next);
                }
            }
            return ans;
        }
        
        public void follow(int followerId, int followeeId) {
            followees.putIfAbsent(followerId, new HashSet<>());
            followees.get(followerId).add(followeeId);
        }
        
        public void unfollow(int followerId, int followeeId) {
            if(followees.containsKey(followerId)){
                followees.get(followerId).remove(followeeId);
            }
        }
    }
}
