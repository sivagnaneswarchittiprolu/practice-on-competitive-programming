-- LeetCode 177. Nth Highest Salary
-- URL: https://leetcode.com/problems/nth-highest-salary/
-- Difficulty: Medium | Language: mysql
-- Runtime: 402 ms | Memory: 0.0B | Submitted: 2026-02-22

CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN
  DECLARE M INT;
  SET M = N - 1;
  
  RETURN (
      SELECT DISTINCT salary
      FROM Employee
      ORDER BY salary DESC
      LIMIT 1 OFFSET M
  );
END
