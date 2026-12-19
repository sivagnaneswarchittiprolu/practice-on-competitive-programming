-- LeetCode 511. Game Play Analysis I
-- URL: https://leetcode.com/problems/game-play-analysis-i/
-- Difficulty: Easy | Language: mysql
-- Runtime: 520 ms | Memory: 0.0B | Submitted: 2026-04-03

# Write your MySQL query statement below
select player_id as player_id,min(event_date) as first_login
from Activity
group by player_id
