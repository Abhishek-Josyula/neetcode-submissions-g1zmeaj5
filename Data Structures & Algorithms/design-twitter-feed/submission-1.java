class Twitter {

    public Twitter() {
        tweets = new HashMap<Integer, PriorityQueue<Tweet>>();
        followMap = new HashMap<Integer, HashSet<Integer>>();
        comparert = new Tweetcompare();
        qcompare = new UserTwtCompare();
    }

    private Tweetcompare comparert;
    private UserTwtCompare qcompare;

    private HashMap<Integer, PriorityQueue<Tweet>> tweets;
    
    private HashMap<Integer, HashSet<Integer>> followMap;

    private record Tweet(int tweetId, int tweettime, int userId) {}

    private class Tweetcompare implements Comparator<Tweet>{
        @Override
        public int compare(Tweet t1, Tweet t2){
            return t2.tweettime-t1.tweettime;
        }
    }

    private class UserTwtCompare implements Comparator<PriorityQueue<Tweet>>{
        @Override
        public int compare(PriorityQueue<Tweet> q1, PriorityQueue<Tweet> q2){
            int s1 = q1.peek().tweettime;
            int s2 = q2.peek().tweettime;

            return s2-s1;
        }
    }

    private int time = 0;

    public void postTweet(int userId, int tweetId) {
        time++;
        PriorityQueue<Tweet> usertweets = tweets.getOrDefault(userId, new PriorityQueue<Tweet>(comparert));
        Tweet t = new Tweet(tweetId, time, userId);
        usertweets.offer(t);
        tweets.put(userId, usertweets);
    }

    private void addTweet(Tweet addt) {
        PriorityQueue<Tweet> usertweets = tweets.getOrDefault(addt.userId, new PriorityQueue<Tweet>(comparert));
        usertweets.offer(addt);
        tweets.put(addt.userId, usertweets);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> feed = new ArrayList<Integer>();
        HashSet<Integer> userfollowmap = followMap.getOrDefault(userId, new HashSet<Integer>());
            PriorityQueue<PriorityQueue<Tweet>> tweetOrder = new PriorityQueue<PriorityQueue<Tweet>>(qcompare);
            if (!userfollowmap.contains(userId) && (tweets.getOrDefault(userId, new PriorityQueue<Tweet>()).size()>0)){
                tweetOrder.offer(tweets.get(userId));
            }

            for (int pid : userfollowmap){
                if (tweets.containsKey(pid) && tweets.get(pid).size()>0){
                    tweetOrder.offer(tweets.get(pid));
                }
            }
            List<Tweet> consumedtwts = new ArrayList<Tweet>();
            while(feed.size()<10 && tweetOrder.size()>0){
                PriorityQueue<Tweet> ptwt = tweetOrder.poll();
                if (ptwt!=null){
                    Tweet usrfeedele = ptwt.poll();
                    consumedtwts.add(usrfeedele);
                    feed.add(usrfeedele.tweetId);
                    if (ptwt.size()>0){
                        tweetOrder.offer(ptwt);
                    }
                }
            }

            for (Tweet readdt : consumedtwts){
                addTweet(readdt);
            }


        return feed;
    }
    
    public void follow(int followerId, int followeeId) {
        HashSet<Integer> userfollowmap = followMap.getOrDefault(followerId, new HashSet<Integer>());
        userfollowmap.add(followeeId);
        followMap.put(followerId, userfollowmap);
    }
    
    public void unfollow(int followerId, int followeeId) {
        HashSet<Integer> userfollowmap = followMap.getOrDefault(followerId, new HashSet<Integer>());
        if (userfollowmap.contains(followeeId)){
            userfollowmap.remove(followeeId);
        }
        followMap.put(followerId, userfollowmap);
    }
}
