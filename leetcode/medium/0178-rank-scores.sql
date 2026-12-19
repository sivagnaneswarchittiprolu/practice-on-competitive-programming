-- LeetCode 178. Rank Scores
-- URL: https://leetcode.com/problems/rank-scores/
-- Difficulty: Medium | Language: mysql
-- Runtime: 386 ms | Memory: 0.0B | Submitted: 2026-04-13

select score, 
        DENSE_RANK() over (order by score desc) as `rank`
from scores
