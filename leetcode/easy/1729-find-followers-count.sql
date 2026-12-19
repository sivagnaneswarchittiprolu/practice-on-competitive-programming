-- LeetCode 1729. Find Followers Count
-- URL: https://leetcode.com/problems/find-followers-count/
-- Difficulty: Easy | Language: mysql
-- Runtime: 809 ms | Memory: 0.0B | Submitted: 2026-07-23

# Write your MySQL query statement below
select user_id,count(distinct follower_id) as followers_count from followers
group by user_id
