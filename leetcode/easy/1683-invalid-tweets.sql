-- LeetCode 1683. Invalid Tweets
-- URL: https://leetcode.com/problems/invalid-tweets/
-- Difficulty: Easy | Language: mysql
-- Runtime: 657 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select tweet_id from tweets
where LENGTH(content)>15
